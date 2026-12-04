# Приёмка полного цикла PikoNest

## Alpha milestone — owner decision, 2 November 2026

The first deliverable is an **alpha**. Lua may still be necessary for gameplay
outside the supported visual paths; broader no-Lua creation follows in updates.
This supersedes earlier statements requiring the whole no-Lua product before any
first milestone. Full-product tasks/acceptance remain open, with no genre locked
tools. Setup, data preservation, declared supported journeys and explicit owner
APK publication approval still matter. [Alpha scope and gates](ALPHA_SCOPE.md).
Handheld use remains paused. Next: verify backup/recovery locally, then complete
first-run/runtime/provider/physical journeys when the owner permits device use.

План проверок от 2026-10-03. **Все ACC-сценарии ниже пока открыты.** Отдельные
операции уже доказаны в lab, но целые сценарии нельзя отмечать выполненными по
существованию классов, экранов, образцов или ранее снятых скриншотов.

Связи: [план](ROADMAP.md), [задачи](BACKLOG.md), [текущее состояние](STATUS.md).

## 2026-11-01 starter and help acceptance still open

Lab 0.0.86 adds Little explorer, Light puzzle and shared optional help. When
console use is authorized, create each via the native selector, win/restart in
official PICO-8, change appearance, a rule, a tile and an event sound through the
general tools, then Test/return/Undo/recover/reopen/export. Run exports independently.
Repeat the equivalent steps from Blank; include hero-free editing and All tools
access. Check compact/wide physical input, touch, previous-project preservation,
failed creation and unassisted novice use. Host traces/previews do not close ACC-09.
[Evidence](showcase/0.0.86-en/README.md).

## 2026-10-23 tile-art acceptance still open

Lab 0.0.85 adds map-context tile painting and shared/independent copies. When
console access is authorized, create a tile from Blank using physical controls,
paint repeated cells, edit all uses and make an independent variant. Repeat with
touch drags/eraser, interrupted-stroke recovery, draft Test/return, failed save,
Save/Undo/reopen/export. Verify flags, object/frame references, lower shared-memory
preservation and compact/wide readability. Include a hero-free map and a novice
finding New tile without developer guidance. Host previews are not native captures.
[0.0.85 evidence](showcase/0.0.85-en/README.md).

## 2026-10-23 world/camera acceptance still open

Lab 0.0.84 locally connects map painting and camera setup to Game view. When device
access is authorized, paint/erase beyond the first screen, select tiles and move
objects using physical controls on compact/wide layouts. Test fixed/follow/room
cameras, world-edge movement, screen-space HUD and restart in official PICO-8.
Verify target deletion protection, hide/shrink preservation, field/picker recovery,
one Save/Undo, animation/audio retention, Test/return and independent exported-cart
playback. Compare all shared-gfx/protected files. Include a hero-free map and novice
review of tile discovery. Host previews/traces do not close these gates.
[0.0.84 evidence](showcase/0.0.84-en/README.md).

## 2026-10-23 music acceptance still open

Lab 0.0.83 adds local pattern/composition and nested phrase workflows. After device
access is authorized, create two patterns and an independent phrase copy, compare
loop/stop/unequal-speed/length behavior with official PICO-8, audition and stop
without changing system mute, and return to an unsaved phrase. Test three-part
music plus effects, explicit four-part interruption, win/loss stop order and restart.
Save/Undo/recover/reopen/export the complete composition, compare protected files,
and independently play the exported cart. Cover physical controls, compact/wide
screens and novice/owner review. Local Lua traces stub audio and cannot close these
gates. [0.0.83 evidence](showcase/0.0.83-en/README.md).

## 2026-10-23 audio acceptance still open

Lab 0.0.82 adds locally tested SFX editing and event bindings; no sound was played
on a device. Once console use is authorized, create an effect from Blank using
physical controls, set speed/loop, Listen/Stop/replay/return, and verify mute stays
unchanged. Bind start, collection/toggle and win/loss; confirm one-shot events,
restart and same-frame channel priority. Edit a shared sound, make an independent
copy, cancel/Undo/recover/reopen and export it to ordinary PICO-8. Compare notes,
custom instruments and loops with official playback, and preserve imported
advanced audio data. Music composition and shared-channel acceptance remain
separate unfinished work. [Contract](SFX_EDITOR.md) · [evidence](showcase/0.0.82-en/README.md).

## 2026-10-23 contextual Game view acceptance still open

Labs 0.0.79–81 add visual relationships, names, explicit choices and a connected
rule overview. Local tests/host layouts are not native or physical-input evidence.
On authorized device access, cover both collection and hero-free switch journeys:
name/select/link, choose goals and identify their participants, edit/remove rules,
resolve a named dependency, cancel back to the originating entry, recover a draft,
Test/return, save/Undo/reopen and independent export. Include animation drafts from
the overview, compact/wide screens, touch and physical controls, then novice/owner
review. Retain protected-file comparisons. [0.0.81 evidence](showcase/0.0.81-en/README.md).

## 2026-10-23 animation evidence boundary

Lab 0.0.78 has local data/workflow tests and a built APK. The final native frame
journey and official-runtime animation checks were not completed: the owner
requested no further console use. An initial install/project copy is not proof
of playback, recovery, controller ergonomics or export. See the
[validation record](showcase/0.0.78-en/README.md). All ACC scenarios remain open.

## Запись результата

Для каждого прогона фиксировать commit/APK, модель/Android/экран/controller,
версию официального PICO-8, исходные проекты, режим ввода, шаги, ожидаемое и
фактически наблюдаемое, screenshot/log и остаточные ограничения.

Разделять четыре результата:

1. **Данные/автотесты:** корректные операции, границы, сохранность.
2. **Официальный runtime:** именно сохранённый результат исполняется как ожидалось.
3. **Устройство/UX:** реальный путь, видимый фокус, чтение, контроллер, возврат.
4. **Владелец:** конкретный одобренный результат и оставшиеся замечания.

ADB-инъекция ввода полезна для регрессий, но не заменяет физическую эргономику.
Preview не равен runtime. Возврат процесса не равен успешной игре. Одобрение
пиксельной основы не равно одобрению всех новых инструментов.

## Общий UX-контракт — UX02–UX09 / issue #2

Предложение [UX_DIRECTION](UX_DIRECTION.md) проверяется на конечном пользовательском
пути каждого пакета, не числом перекрашенных экранов. Эти пункты пока **не пройдены**.

- [ ] Пользователь различает вход, проект, инструмент, фокус, сохранённое и черновик;
  может ответить на семь вопросов из [аудита](UX_AUDIT.md) без инструкции разработчика.
- [ ] A/B/Select/Start и Undo/Redo соответствуют видимым подсказкам; переключение
  A/B обновляет обработчик и подпись вместе. Основные пути доступны без touch,
  клавиатуры, плечевых кнопок/триггеров; физическая проверка отдельно от ADB.
- [ ] Навигация не меняет данные. B из preview возвращает к правке; выход из
  неприменённой формы сохраняет выбор продолжить/применить/отменить. Copy/delete
  называют ресурс/использование/проект и показывают последствия до записи.
- [ ] Test с черновиком не молчит и не запускает старые данные как новые; после
  записи одна операция Undo/Redo. Ошибка записи сохраняет черновик. Reopen и
  process recovery возвращают контекст без автоматического опасного подтверждения.
- [ ] Play возвращается к той же игре, Test — к проекту/инструменту/ресурсу/полю
  с фокусом, масштабом и прокруткой. Неизвестный сеанс не выдаётся за успешный
  тест и не создаёт второй runtime; его причина проверяется на контролируемом
  запуске отдельно от исторических доказательств R03.2.
- [ ] Пустое состояние, отсутствие runtime, неподдержанный Lua и отказ записи
  имеют понятное следующее действие. Обязательного открытия Lua в простом
  авторском пути нет; исходные файлы, shared-данные, библиотеки и избранное сохранены.
- [ ] Обычный, компактный, широкий и портретный варианты сохраняют читаемый текст,
  один фокус и доступные действия; длинные RU/EN строки не прячут риск/числа.
  EN-пробник проверяет компоновку, не закрывает полную локализацию Q07.
- [ ] Владелец посмотрел конкретный результат и замечания записаны отдельно от
  технических проверок; ни один пилот сам по себе не разрешает GitHub APK Release.

Для UX02 обязательны входы/списки/копия/возврат; для UX03 добавляются форма,
preview, история, Test и ошибки; UX04 проверяет это на фоновых слоях; UX05 —
на очередном подключённом инструменте. Проверки данных/состояний выполняются
при реализации, одна сборка/установка/пачка свидетельств — на готовый пакет.
Не повторять весь старый корпус после каждой правки подписи без новой причины.

## ACC-01 — первая собственная игра из пустого картриджа

Для подключённых экранов также действует общий UX-контракт выше; он не заменяет
полный игровой сценарий или отдельную приёмку владельца.

Этап M1; C01–C03/C06, начальный G04, H01/H02, существующие create/save/Test/export.

**Критерий владельца от 2026-10-04:** отдельный обязательный прогон простой
собственной игры из blank **без открытия Lua**. Через инструменты задать ввод,
состояние, условие цели и перезапуск, разместить свои ресурсы, изменить правило,
пройти Undo/Save/Test/возврат/reopen/export. Обязательный поиск строки, соединение
фрагментов кода или просмотр Lua для подтверждения не засчитываются. После
появления звука/анимации тот же принцип применяется в ACC-02/03. Добровольное
изучение и редактирование Lua проверяется отдельно как возможность.
Технический прогон 0.0.39 ниже использовал редактор Lua и не закрывает этот критерий.

- [ ] Собственная простая игра без открытия Lua; готовый игровой шаблон не заменяет создание.

2026-10-18: [Game view 0.0.77](showcase/0.0.77-en/README.md) adds two native
Blank journeys without Lua: movement/contact collection with a hazard, and linked
switches without a hero. Observed official outcomes/reset, native behavior recovery,
exact Undo/Redo, draft Test/return/cancel and final-APK reopening, reopen and exact exports.
Collection export also ran in official PICO-8 outside PikoNest. This is technical
progress toward ACC-01/ACC-09, not closure: injected input and a touched Android
Save button do not prove physical, novice or owner acceptance. N/S remain open.

2026-10-07: [числовой сценарий 0.0.69](showcase/0.0.69-en/README.md)
собран через UI из нового blank без открытия Lua: начальные значения, кнопочный
ввод, условие цели, сброс и два индикатора. Проверены сохранение, восстановление
черновика, Undo/Redo и побайтный экспорт. Связи с координатами ресурсов,
успешный Test в официальном PICO-8 и полный физический контроллерный прогон
остаются открытыми; ACC-01 этим этапом не закрывается.

2026-10-04: [технический сквозной прогон](design/android-acc01-39/README.md)
из нового `blank-0004` прошёл через UI, Test, Undo/Redo, диагностику, повторное
открытие и независимый запуск экспорта. Авторские правки — контроллерные события
ADB; gameplay — ADB Z/X; системный Save завершён касанием. Физическая эргономика,
экспорт без touch, самостоятельность новичка и приёмка владельца не доказаны.
Поэтому продуктовые чекбоксы ниже остаются открытыми.

- [ ] Создать blank без обязательного имени, героя или жанра.
- [ ] Через UI с контроллера вставить/изменить обычные callback, ввод и состояние;
  нарисовать примитив либо явно подключить самостоятельно нарисованный спрайт.
- [ ] Сделать простое условие цели/победы и перезапуск — например, игровое поле
  с выбором клеток. Полностью готовый шаблон не заменяет этот шаг.
- [ ] Test → увидеть своё правило → вернуться к той же позиции кода/ресурса.
- [ ] Изменить правило, Undo/Redo, снова проверить; намеренно допустить и исправить
  ошибку. Raw error/переход доступны только в пределах реально наблюдаемого backend.
- [ ] Закрыть/открыть приложение, продолжить проект, экспортировать `.p8` и открыть
  его обычным официальным PICO-8 без metadata/библиотеки мастерской.

Нельзя засчитать путь, если разработчик заранее вписал рабочую логику в файл,
подменил заготовку, использовал терминал для создания игры или обязательную
внешнюю клавиатуру. Возможности клавиатуры проверяются отдельно как улучшение.

## ACC-02 — графика, поле/мир, анимация и фон

Этап M2; G01–G04, N01–N03, M01–M03.

0.0.65: [технический N02.3/G04](design/android-camera-uses-65/README.md) — камера
для двух размещений с возвратом, повторная правка, копия в тех же координатах,
явный переход к экрану, отмена удаления/Undo и compact recovery пройдены без Lua
через ADB-кнопки. Официальный runtime подтвердил сдвинутую карту и неподвижную
экранную часть, восемь полных кадров совпали. Все 47 прежних файлов сохранены.
Это не закрывает физическую UX-приёмку, связи поведения или весь ACC-02.

0.0.64: [технический N01.3/G04](design/android-animation-uses-64/README.md) —
спрайт из списка превращён в анимацию без Lua; повторная форма, длительности,
копия с другим положением, удаление/отмена/Undo, recovery и официальный Test
пройдены ADB-событиями. В восьми кадрах наблюдаются оба состояния; ресурсы и
46 прежних файлов сохранены. Связь со состояниями/событиями, общий путь камеры
и физическая UX-приёмка этим не закрываются.

0.0.63: [технический путь областей карты G03.4](design/android-map-regions-63/README.md)
прошёл на отдельной копии: копия/перекрывающийся перенос/очистка, preview/Cancel,
Undo/Redo, восстановление незаконченной правки и явное подтверждение shared gfx.
В официальном PICO-8 совпала сцена с верхней и нижней частями карты, сохранены
все прежние проекты/ресурсы. Это не закрывает G01/G03/ACC-02: shared-кисти,
анимация/камера в общем пути и физическая приёмка ещё впереди.

0.0.62: [ограниченный технический G04.2](design/android-uses-62/README.md) прошёл
из blank через контроллерные события ADB без открытия Lua: свои пиксели и карта,
несколько использований, отдельная правка, удаление/Undo/Redo, восстановление,
Test/возврат. Это статическая сцена с плоским draw, не полная ACC-02 или простая
игра с правилами. Сложные контексты и физическая эргономика ещё не приняты.

Уточнение 2026-10-04: операции проверяются как путь базовых редакторов по
[CORE_TOOLS](CORE_TOOLS.md), без обязательного готового шаблона. Сначала G04.2:
собственные спрайты/карта → несколько использований → повторная правка одного
из списка → удаление/Undo → Save/Test/reopen. Для заявленного поддержанного пути
ручной поиск строки вставки в Lua не заменяет связь редакторов. Неизвестный Lua
сохраняется с явным объяснением границы. Этот пакет не закрывает весь ACC-02.

- [ ] Нарисовать небольшую, крупную и прямоугольную графику; выделить, копировать,
  преобразовать и отменить. Выбрать/изменить флаги без повреждения соседей.
- [ ] Построить карту тайлами; проверить область общей памяти gfx/map и объяснение
  конфликта. Сохранить исходные данные при Cancel/ошибке.
- [ ] Подключить карту/ресурсы к реальной отрисовке; разместить несколько
  использований, взаимодействие/столкновение и UI в экранных координатах.
- [ ] Создать последовательность кадров, изменить порядок/скорость/loop, preview/stop;
  связать известное событие/состояние, проверить после ручной правки кода.
- [ ] Настроить камеру, дальний план с параллаксом и слой с самостоятельным движением;
  проверить стыки повтора и неподвижный HUD.
- [ ] Повторить общие операции в пазле без героя; доступ к инструментам тот же.
- [ ] Запустить экспорт вне PikoNest; вернуться к выбранному кадру/слою/тайлу.

## ACC-03 — музыка, SFX, игровые события и эффекты

Этап M3; S01–S05, M01/M04–M06, H01–H03.

- [ ] Создать SFX с нуля, изменить параметры нот/фразы/повтора; создать независимую
  копию используемого ресурса; сравнить с official runtime.
- [ ] Набрать мелодию и сопровождение, собрать паттерны каналов/последовательность,
  указать loop/stop, прослушать отдельную партию и всю композицию.
- [ ] Привязать звук к известному событию игры вместе с музыкой; проверить общие
  каналы и отсутствие непреднамеренных изменений других SFX/паттернов.
- [ ] Создать burst/stream частиц и экранный эффект, изменить параметры, остановить
  preview, вставить, Undo и снова применить. Проверить графическое состояние и нагрузку.
- [ ] Эффект срабатывает и в hero-free событии, и в игре с персонажем. Повторные
  запуски не увеличивают число частиц бесконечно; update/draw и 30/60 режимы учтены.
- [ ] Всё доступно контроллером, free-form Lua остаётся редактируемым, контекстная
  справка возвращает в прежнюю позицию. Изменения переживают повторное открытие.

Уважать системный mute, явные Play/Stop и отключённое автопрослушивание.
Физическое прослушивание — отдельное доказательство; молчаливый тест не доказывает
качество звука. UI не включает звук или фоновую музыку самостоятельно.

## ACC-04 — библиотека и ремикс

Этап M4; P05/P07, B01–B04, все соответствующие редакторы.

- [ ] Из Play открыть read-only содержимое `.p8`/поддержанного `.p8.png`; выбрать
  ресурс, посмотреть/прослушать; оригинал остаётся неизменным.
- [ ] Сохранить спрайт/анимацию/тайлы-карту/SFX/музыку/VFX с источником и зависимостями;
  известное авторство/лицензия сохраняются, неизвестное не выдумывается.
- [ ] Удалить доступ к исходнику, вставить запись в другой проект через preview
  конфликтов/слотов; все необходимые зависимости перенесены одной операцией.
- [ ] Cancel, отказ записи и Undo оставляют исходные данные; повтор вставки
  создаёт работающий cart. Запуск не требует файла библиотеки.
- [ ] Создать ремикс копией, переименовать, изменить логику/графику/звук, повторно
  открыть и экспортировать. Оригинальная игра не заменена.

Извлечённый спрайт не считается автоматически извлечённой анимацией/механикой.
Неизвестные вычисляемые ссылки показываются как ограничение анализа.

## ACC-05 — главы, перенос, история и сохранения

Этап M4; P01–P08, C04/C05, R05, B05.

- [ ] Создать проект из двух обычных carts и include; настроить переход туда/обратно
  с параметрами, чтение данных и сохранение игрового прогресса.
- [ ] Перенести ресурсы между главами; лимиты видны для каждого cart, общая запись
  библиотеки не меняет остальные главы без явного обновления.
- [ ] После Test, выхода и нового запуска сохранения доступны; записи в рабочую
  копию не исчезают вместе с временной сессией.
- [ ] Проверить отсутствующий файл, неподдержанный путь и внешнее изменение:
  понятное восстановление/Save Copy, без молчаливой подмены/перезаписи.
- [ ] Экспортировать полный набор и открыть его в обычном PICO-8; импортировать
  обратно и продолжить. Резервную копию восстановить в отдельное расположение.
- [ ] Проверить постоянную историю и одну отмену многоресурсной операции после
  process death; миграция app/metadata не портит canonical source.

## ACC-06 — чистая установка, папки и Splore

Lab 0.0.91 locally connects the external library. Native gates remain open: test
empty/existing library activation, mixed project/library locations, metadata and
buffer reuse, interrupted canonical-name gaps, lost grants/SD, reconnect and explicit
older originals. Verify no hidden resource loss, stale fallback or merge. Preserve
historical codec records and unknown data. Full reinstall backup is a separate gate.
The owner reaffirmed no handheld use on 2 November; do not run these checks yet.

Lab 0.0.90 locally connects external working Projects. All acceptance boxes remain
open: exercise actual activation/cancellation, lost tree grant/SD, interruption at
each rename/journal boundary, reopen/Undo/export, imported metadata and unknown Lua,
reconnect plus explicit older-internal workspace selection. Compare originals,
external carts, retained versions and private drafts. Confirm no stale fallback or
merge is implied. Library, saves and full reinstall/backup acceptance stay separate.

Lab 0.0.87 locally implements optional first-entry guidance, Games-tree verification
and prepare-without-launch. All checkboxes below remain open. When device use is
authorized, exercise cold entry, later/re-entry, existing-data upgrade, Android
picker cancel/revocation, process death during check/import/prepare, insufficient
space, ZIP replacement and retry, then optional Test/return. Confirm old runtime,
projects, saves and assets remain intact. The three reserved destinations are not
active storage and cannot satisfy the four-folder criterion.

Этап M5; R01–R08, P02/P03/P08, A06.

Проводить в отдельном чистом тестовом профиле/окружении или с проверенной копией
данных, не уничтожая рабочую установку владельца ради теста.

- [ ] Поставить APK, выбрать/сохранить четыре назначения, импортировать правильный
  купленный архив по понятной инструкции. Терминал/ручной rootfs не нужны.
- [ ] Подготовить среду, проверить и активировать runtime, сыграть и вернуться.
- [ ] Ошибочный ZIP/версия/ABI, отмена, нехватка места и прерывание оставляют старую
  установку/файлы; повтор или rollback имеют пользовательский путь.
- [ ] Новые проекты и ресурсы реально сохраняются в выбранных местах. Смена места
  отличает подключение от переноса; потеря разрешения/SD имеет восстановление.
- [ ] Скачать новую игру через Splore, увидеть в выбранных Downloads/Play,
  перезапустить без сети и запустить; связанный cart проверить отдельно.
- [ ] Отложить runtime-настройку и открыть редактор; поздний Test возвращает к
  нужному шагу и затем в исходную работу.

## ACC-07 — повседневная игра и внешние лаунчеры

На 4 декабря 2026 г. лабораторная версия 0.0.97 готова к проверке по [матрице issue №20](launchers/CHECKS.md). Проверки через реальные Android-лаунчеры отложены по просьбе владельца.

Этап M5; L01–L03, R03/R05/R08.

- [ ] Несколько корней/подпапок, text/PNG, covers, recent/favorites, rename/move;
  browse → Play → exit восстанавливает выбор без создания проекта.
- [ ] Beacon и Retroid Launcher: холодный/тёплый вход → официальный runtime →
  правильный возврат. Проверить доступный и отсутствующий runtime/доступ к файлу.
- [ ] Home, сон, выгрузка host, сбой runtime, повторный intent, запуск другого cart:
  нет второго скрытого сеанса, перезаписи snapshot текущей игры или вечного busy.
- [ ] Неподдержанный cart, неверный URI, missing dependency и отмена setup не
  выдаются за игру и не теряют исходную точку входа.
- [ ] Избранное/прогресс сохраняются; Play и Workshop остаются разными путями.

## ACC-08 — итоговая приёмка продукта

Этап M6; Q01–Q06.

Технические пункты собирают доказательства для Q04 совместно с Q01–Q03/Q05.
Последний пункт — отдельный Q06: успешная техническая проверка не отмечает его
автоматически и не требует заранее полученного разрешения выпуска.

- [ ] В приложении закончены минимум три небольшие собственные игры: пазл без
  героя, игра с картой/анимацией и игра с динамическими объектами/эффектами.
  Каждая проходит создание → правка → ошибка/исправление → Test → экспорт.
- [ ] Общие инструменты доступны в blank, всех шаблонах и поддержанном импорте;
  справка/обучение необязательны, данные и код доступны для самостоятельной правки.
- [ ] Все ACC повторены после обновления приложения с существующими данными.
- [ ] Проверены компактный/широкий/портретный UI и экраны ошибок, remapping/A-B,
  controller-only пути, optional touch/keyboard. Размерные override не считаются
  вторым реальным устройством; заявленная поддержка ограничена доказательствами.
- [ ] Зафиксированы отзывчивость/ресурсы/стабильность, качество звука отдельно,
  доступные recovery/backup и понятная инструкция с фактическими ограничениями.
- [ ] Владелец прошёл значимые сценарии, замечания учтены, явно подтвердил полную
  удовлетворённость. Затем отдельно разрешён конкретный GitHub APK release.

## ACC-09 — простота создания, UX06–UX09

Дополнение 2026-10-08. **Открыто.** Основание —
[CREATION_EXPERIENCE](CREATION_EXPERIENCE.md). Документ и браузерный макет —
материал обсуждения, не доказательство native UX, ACC-01–03 или runtime.

- [ ] Новичок проходит Little explorer и Light puzzle из blank по короткому
  описанию желаемой игры, без пошаговой подсказки разработчика. Отдельно проходят
  варианты из шаблонов; готовый шаблон не засчитывается как создание из blank.
- [ ] Нет обязательного знания адреса спрайта, shared-memory раскладки, callback,
  внутренних имён переменных или ручного связывания x/y. Осмысленные игровые
  решения (что двигается, когда срабатывает правило) остаются понятными и явными.
- [ ] С контроллера выбрать перекрывающийся/невидимый элемент через Elements,
  изменить графику, поведение и правило, отменить, сохранить и открыть заново.
  Touch, клавиатура, плечевые кнопки и прохождение урока не обязательны.
- [ ] Повторный Test возвращает выбранный элемент, форму, черновик, масштаб и
  фокус. Runtime-состояние не перезаписывает исходную композицию. Обычный экспорт
  исполняется независимо; браузерная симуляция не заменяет эту проверку.
- [ ] Once-per-press не повторяется при удержании; held и state-entry различимы.
  Перезапуск сбрасывает заявленные состояния/таймеры/звук, а не только вызывает
  `_init()`. Неизвестный результат Test не отмечается успешным.
- [ ] Общая графика: изменить все / независимая копия / отмена. Недостаток места,
  неизвестные ссылки и внешняя правка сохраняют черновик и исходные данные.
  Нет лишнего технического review на каждом безопасном обычном действии.
- [ ] У шаблона можно изменить цель/правило, удалить содержимое и продолжить с
  теми же инструментами. У пазла не появляется обязательный герой/физика.
- [ ] Зафиксированы время до первого осмысленного Test, возвраты к меню,
  непонятные слова, ошибки и вмешательства помощника. Помощь не скрывается в
  отчёте; приёмка не выводится из количества кликов или существования классов.
- [ ] Владелец отдельно принимает конкретные экраны; проверены квадратный,
  широкий и компактный варианты с читаемым текстом и доступными действиями.

## Открытые измерения и отдельные эксперименты

Численные бюджеты времени запуска, реакции редактора, памяти и набора устройств
ещё нужно определить по измерениям в Q01/Q03/R06; не подставлять придуманные
значения. Модульные/форматные проверки выполняются по мере правок, а тяжёлые
сквозные прогоны — на объединённых сценариях и после значимых изменений.

Linux/Link/Online имеют отдельную приёмку X01–X05. Их отсутствие не закрывает
и не отменяет обязательные локальные редакторы, сохранность и удобство Android.
