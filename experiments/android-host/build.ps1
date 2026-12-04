param(
    [string]$SdkRoot = (Join-Path $env:LOCALAPPDATA 'Android\Sdk'),
    [string]$JdkRoot = (Split-Path (Split-Path (Get-Command javac -ErrorAction Stop).Source)),
    [string]$BuildToolsVersion = '36.0.0',
    [string]$Platform = 'android-34',
    [switch]$HostOnly,
    [switch]$SkipCoreTests,
    [switch]$ValidationOnly,
    [switch]$Beta,
    [string]$SigningKeystore
)
$ErrorActionPreference = 'Stop'
if($Beta -and ($HostOnly -or $ValidationOnly)){throw 'Beta packaging requires the normal integrated application identity'}
if($Beta -and (-not $SigningKeystore -or -not $env:PIKONEST_SIGNING_PASSWORD)){throw 'Beta signing requires an explicit keystore and process-local PIKONEST_SIGNING_PASSWORD'}
$pikoRoot = (Resolve-Path (Join-Path $PSScriptRoot '..\..')).Path
$pikoBuild = Join-Path $pikoRoot ('.local\android-host-build\' + [guid]::NewGuid().ToString('N'))
$pikoArtifacts = Join-Path $pikoRoot '.local\artifacts'
$pikoTools = Join-Path $SdkRoot ('build-tools\' + $BuildToolsVersion)
$pikoAndroid = Join-Path $SdkRoot ('platforms\' + $Platform + '\android.jar')
$pikoJava = Join-Path $JdkRoot 'bin\java.exe'
$pikoJavac = Join-Path $JdkRoot 'bin\javac.exe'
$pikoJar = Join-Path $JdkRoot 'bin\jar.exe'

function Invoke-PikoTool([string]$Program, [string[]]$Arguments) {
    & $Program @Arguments
    if ($LASTEXITCODE -ne 0) { throw "$Program failed with exit code $LASTEXITCODE" }
}

New-Item -ItemType Directory -Force -Path $pikoBuild,$pikoArtifacts,
    (Join-Path $pikoBuild 'classes'),(Join-Path $pikoBuild 'tests'),(Join-Path $pikoBuild 'dex') | Out-Null
$pikoCore = @(Get-ChildItem (Join-Path $PSScriptRoot 'core') -Recurse -Filter '*.java' | ForEach-Object FullName)
$pikoCore += @(Get-ChildItem (Join-Path $pikoRoot 'experiments\p8-roundtrip\core') -Recurse -Filter '*.java' | ForEach-Object FullName)
$pikoSources = @(Get-ChildItem (Join-Path $PSScriptRoot 'src') -Recurse -Filter '*.java' | ForEach-Object FullName)
if(-not $HostOnly) { $pikoSources += @(Get-ChildItem (Join-Path $pikoRoot 'experiments\runtime-restart\android') -Recurse -Filter '*.java' | ForEach-Object FullName) }
if($ValidationOnly) {
    if($HostOnly){throw 'Clean validation requires the integrated runtime'}
    $pikoValidationSources=Join-Path $pikoBuild 'validation-sources'
    New-Item -ItemType Directory -Force $pikoValidationSources | Out-Null
    $pikoCounter=0
    $pikoSources=@($pikoSources | ForEach-Object {
        $pikoCounter++;$pikoCopy=Join-Path $pikoValidationSources ("source$pikoCounter\"+[IO.Path]::GetFileName($_))
        New-Item -ItemType Directory -Force ([IO.Path]::GetDirectoryName($pikoCopy)) | Out-Null
        [IO.File]::WriteAllText($pikoCopy,[IO.File]::ReadAllText($_).Replace('art.pikoos.runtimelab','art.pikoos.cleanlab'),[Text.UTF8Encoding]::new($false))
        $pikoCopy
    })
}
$pikoTests = @(Get-ChildItem (Join-Path $PSScriptRoot 'tests') -Filter '*.java' | ForEach-Object FullName)

# Compile/test the domain with the JDK alone, proving no Android dependency.
if(-not $SkipCoreTests) {
Invoke-PikoTool $pikoJavac (@('--release','8','-encoding','UTF-8','-d',(Join-Path $pikoBuild 'tests')) + $pikoCore + $pikoTests)
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'LuaInsertTest',(Join-Path $PSScriptRoot 'assets\blank.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'LuaSymbolsTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'LuaCallTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'LuaRuleTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'SpritePlacementTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'MapWorkflowTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'MapRegionTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'MapToolsTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'SharedEditingTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'SharedOperationsTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'StrokeBufferTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'GameCanvasTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'PlayModelTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'GameRelationshipsTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'GameIdentityTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'GameRulesOverviewTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'SfxDataTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'SoundWorkflowTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'MusicDataTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'MusicWorkflowTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'WorldWorkflowTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'WallWorkflowTest',$pikoRoot)
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'PassageWorkflowTest',$pikoRoot)
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'PlateWorkflowTest',$pikoRoot)
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'TileWorkflowTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'StarterWorkflowTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'GameAnimationTest',$pikoRoot)
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'FlagsTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'TileProbeTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'AreaProbeTest',(Join-Path $pikoArtifacts 'area-probe-tests.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'TileMotionTest',(Join-Path $pikoArtifacts 'motion-tests.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'SpriteAnimationTest',(Join-Path $pikoArtifacts 'animation-tests.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'AnimationEditTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'WorldCameraTest',(Join-Path $pikoArtifacts 'camera-tests.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'BackgroundLayerTest',(Join-Path $pikoArtifacts 'background-tests.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'BackgroundLayersTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'GameUsesTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'AnimationUsesTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'CameraUsesTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'UsesEditorTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'BackgroundUsesTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'GameRulesTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'CoordinateBindingTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'RoomCameraTest',(Join-Path $pikoArtifacts 'room-camera-tests.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'DoorTransitionTest',(Join-Path $pikoArtifacts 'door-tests.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'CatalogueTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'AssetFavoritesTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'LuaBranchesTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'LuaBranchActionsTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'LuaActionChangeTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'ParameterPresetTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'LuaNavigationTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'RuntimeDiagnosticTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'RuntimeMenuTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'RuntimeSessionTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'RuntimeRecoveryTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'RuntimeHomeMigrationTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'RuntimeBootIdentityTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'LuaEditorTest',(Join-Path $PSScriptRoot 'assets\blank.p8'),(Join-Path $PSScriptRoot 'assets\lights.p8'),(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'FolderSetupTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'FirstRunSetupTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'BackupTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'VerifiedTransferTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'ProjectRepositoryTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'RecoverableReplaceTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'LibraryRepositoryTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'LauncherPathTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'PendingFrontendGameTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'GameTreeTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'PicoIncludesTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'RuntimeFileSetTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'RuntimeArchiveTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'RuntimeProbeTest')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'P8PngTest',(Join-Path $PSScriptRoot 'tests\fixtures\lights-0.2.7.p8.png'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'SploreCacheTest',(Join-Path $PSScriptRoot 'tests\fixtures\lights-0.2.7.p8.png'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'PlayWorkflowTest',(Join-Path $PSScriptRoot 'assets\lights.p8'),(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'LabCartridgeTest',(Join-Path $PSScriptRoot 'assets\workshop.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'WorkshopTest',(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'SpriteWorkflowTest',(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'LibraryWorkflowTest',(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'DrawingWorkflowTest',(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'RegionWorkflowTest',(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'HeroBindingTest',(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'HeroFreeTest',(Join-Path $PSScriptRoot 'assets\blank.p8'),(Join-Path $PSScriptRoot 'assets\lights.p8'),(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'CopyWorkflowTest',(Join-Path $PSScriptRoot 'assets\blank.p8'),(Join-Path $PSScriptRoot 'assets\lights.p8'),(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'AssetLibraryTest',(Join-Path $PSScriptRoot 'assets\moon-garden.p8'),(Join-Path $PSScriptRoot 'assets\blank.p8'),(Join-Path $PSScriptRoot 'assets\lights.p8'),(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'AssetNamingTest',(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'CartridgeImportTest',(Join-Path $PSScriptRoot 'assets\lights.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'CartridgeExportTest',(Join-Path $PSScriptRoot 'assets\lights.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'TransformWorkflowTest',(Join-Path $PSScriptRoot 'assets\blank.p8'),(Join-Path $PSScriptRoot 'assets\lights.p8'),(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'RecolorWorkflowTest',(Join-Path $PSScriptRoot 'assets\blank.p8'),(Join-Path $PSScriptRoot 'assets\lights.p8'),(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'RectangleWorkflowTest',(Join-Path $PSScriptRoot 'assets\blank.p8'),(Join-Path $PSScriptRoot 'assets\lights.p8'),(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'HistoryWorkflowTest',(Join-Path $PSScriptRoot 'assets\blank.p8'),(Join-Path $PSScriptRoot 'assets\lights.p8'),(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'MoveWorkflowTest',(Join-Path $PSScriptRoot 'assets\blank.p8'),(Join-Path $PSScriptRoot 'assets\lights.p8'),(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoBuild 'tests'),'OvalWorkflowTest',(Join-Path $PSScriptRoot 'tests\fixtures\oval-0.2.7.sha256'),(Join-Path $PSScriptRoot 'assets\blank.p8'),(Join-Path $PSScriptRoot 'assets\lights.p8'),(Join-Path $PSScriptRoot 'assets\moon-garden.p8'))

}
Invoke-PikoTool $pikoJavac (@('--release','8','-encoding','UTF-8','-classpath',$pikoAndroid,'-d',(Join-Path $pikoBuild 'classes')) + $pikoCore + $pikoSources)
Invoke-PikoTool $pikoJar @('--create','--file',(Join-Path $pikoBuild 'classes.jar'),'-C',(Join-Path $pikoBuild 'classes'),'.')
Invoke-PikoTool $pikoJava @('-cp',(Join-Path $pikoTools 'lib\d8.jar'),'com.android.tools.r8.D8','--min-api','26','--lib',$pikoAndroid,'--output',(Join-Path $pikoBuild 'dex'),(Join-Path $pikoBuild 'classes.jar'))

$pikoUnsigned = Join-Path $pikoBuild 'unsigned.apk'
Invoke-PikoTool (Join-Path $pikoTools 'aapt.exe') @('package','-f','-M',(Join-Path $PSScriptRoot 'AndroidManifest.xml'),'-A',(Join-Path $PSScriptRoot 'assets'),'-I',$pikoAndroid,'-F',$pikoUnsigned)
Add-Type -AssemblyName System.IO.Compression.FileSystem
Add-Type -AssemblyName System.IO.Compression
$pikoZip = [System.IO.Compression.ZipFile]::Open($pikoUnsigned, [System.IO.Compression.ZipArchiveMode]::Update)
try {
    [System.IO.Compression.ZipFileExtensions]::CreateEntryFromFile($pikoZip,(Join-Path $pikoBuild 'dex\classes.dex'),'classes.dex') | Out-Null
} finally { $pikoZip.Dispose() }
$pikoAligned = Join-Path $pikoBuild 'aligned.apk'
Invoke-PikoTool (Join-Path $pikoTools 'zipalign.exe') @('-f','4',$pikoUnsigned,$pikoAligned)

# Local experiment signing key, never a production credential or tracked artifact.
$pikoKey = Join-Path $pikoArtifacts 'runtime-lab-debug.keystore'
if (-not $Beta -and -not (Test-Path -LiteralPath $pikoKey)) {
    Invoke-PikoTool (Join-Path $JdkRoot 'bin\keytool.exe') @('-genkeypair','-keystore',$pikoKey,'-storepass','android','-keypass','android','-alias','pikoos-lab','-keyalg','RSA','-keysize','2048','-validity','3650','-dname','CN=PIKOOS Runtime Lab')
}
$pikoApk = Join-Path $pikoArtifacts 'pikoos-runtime-lab.apk'
if($Beta){$pikoApk=Join-Path $pikoArtifacts 'PikoNest-0.1.0-beta.3.apk'}
if($ValidationOnly){$pikoApk=Join-Path $pikoArtifacts 'pikonest-clean-validation.apk'}
if(-not $HostOnly) {
    & (Join-Path $pikoRoot 'experiments\android-integrated\package.ps1') -Dex (Join-Path $pikoBuild 'dex\classes.dex') -Output $pikoApk -JdkRoot $JdkRoot -SdkRoot $SdkRoot -ValidationOnly:$ValidationOnly -Beta:$Beta -SigningKeystore $SigningKeystore
    return
}
Invoke-PikoTool $pikoJava @('-jar',(Join-Path $pikoTools 'lib\apksigner.jar'),'sign','--ks',$pikoKey,'--ks-key-alias','pikoos-lab','--ks-pass','pass:android','--key-pass','pass:android','--out',$pikoApk,$pikoAligned)
Invoke-PikoTool $pikoJava @('-jar',(Join-Path $pikoTools 'lib\apksigner.jar'),'verify',$pikoApk)
Get-Item -LiteralPath $pikoApk | Select-Object FullName,Length
Get-FileHash -LiteralPath $pikoApk -Algorithm SHA256 | Format-List
