# Индекс проверок


Общее количество проверок 1С:Стандарты разработки V8: 367

- form: 18
- md: 56
- bsl: 242
- ql: 23
- right: 28



| Код проверки | Наименование |
|--------------|--------------|
| [all-function-path-must-have-return](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/all-function-path-must-have-return.html) | Не все пути функции возвращают значение |
| [apk-00073-functional-option-parameters-limit](../../../com.e1c.v8codestyle.md/check.descriptions/ru/apk-00073-functional-option-parameters-limit.html) | Ограничения на использование параметров функциональных опций |
| [apk-00074-session-params-init](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00074-session-params-init.html) | Инициализацию параметров сеанса следует выполнять в модуле сеанса |
| [apk-00126-md-no-yo-letter](../../../com.e1c.v8codestyle.md/check.descriptions/ru/apk-00126-md-no-yo-letter.html) | Буква «ё» в имени или синониме объекта метаданных |
| [apk-00134-attribute-hint](../../../com.e1c.v8codestyle.md/check.descriptions/ru/apk-00134-attribute-hint.html) | Подсказка реквизита совпадает с синонимом |
| [apk-00136-redundant-group-tooltip](../../../com.e1c.v8codestyle.form/check.descriptions/ru/apk-00136-redundant-group-tooltip.html) | Бессмысленная подсказка группы формы |
| [apk-00137-code-length](../../../com.e1c.v8codestyle.md/check.descriptions/ru/apk-00137-code-length.html) | Длина кода (номера) объектов конфигурации |
| [apk-00139-string-attr-length](../../../com.e1c.v8codestyle.md/check.descriptions/ru/apk-00139-string-attr-length.html) | У реквизита строкового типа допустимая длина фиксированная |
| [apk-00141-unlimited-string](../../../com.e1c.v8codestyle.md/check.descriptions/ru/apk-00141-unlimited-string.html) | Реквизит строкового типа неограниченной длины |
| [apk-00142-query-cast-string](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/apk-00142-query-cast-string.html) | Использование ВЫРАЗИТЬ(... КАК СТРОКА(N)) в запросах |
| [apk-00150-registrar-access](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00150-registrar-access.html) | Самодостаточность регистров: обращение к реквизиту «Регистратор» |
| [apk-00156-delete-synonym-prefix](../../../com.e1c.v8codestyle.md/check.descriptions/ru/apk-00156-delete-synonym-prefix.html) | Префикс «Удалить» в имени устаревшего объекта не согласован с префиксом «(не используется)» в синониме |
| [apk-00157-constants-write-in-txn](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00157-constants-write-in-txn.html) | Запись константы выполняется в транзакции |
| [apk-00180-scheduled-job-start-call](../../../com.e1c.v8codestyle.md/check.descriptions/ru/apk-00180-scheduled-job-start-call.html) | Вызов ПриНачалеВыполненияРегламентногоЗадания в обработчике регламентного задания |
| [apk-00184-scheduled-jobs-manager](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00184-scheduled-jobs-manager.html) | Обращение в программном коде к менеджеру регламентных заданий |
| [apk-00205-query-empty-result](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00205-query-empty-result.html) | Пустота результата запроса проверяется выборкой вместо метода Пустой |
| [apk-00212-query-arithmetic-cast](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/apk-00212-query-arithmetic-cast.html) | Округление результатов арифметических операций в запросах |
| [apk-00260-no-yo-letter](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00260-no-yo-letter.html) | Буква «ё» в коде модулей |
| [apk-00305-type-by-metadata-name](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00305-type-by-metadata-name.html) | Тип значения переменной следует определять сравнением с типом |
| [apk-00306-metadata-via-object](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00306-metadata-via-object.html) | Метаданные объекта получаются через свойство глобального контекста Метаданные |
| [apk-00310-log-event-localization](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00310-log-event-localization.html) | Локализация журнала регистрации |
| [apk-00334-postings-write-order](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00334-postings-write-order.html) | Явная запись движений документа в обработчике проведения |
| [apk-00350-reuse-module-return](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00350-reuse-module-return.html) | Бессмысленные методы в общем модуле с повторным использованием |
| [apk-00429-query-allowed-keyword](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/apk-00429-query-allowed-keyword.html) | Использование ключевого слова РАЗРЕШЕННЫЕ в запросах |
| [apk-00458-subsystem-membership](../../../com.e1c.v8codestyle.md/check.descriptions/ru/apk-00458-subsystem-membership.html) | Объект не входит ни в одну подсистему |
| [apk-00460-non-deprecated-functions](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00460-non-deprecated-functions.html) | Неустаревшая функция в переопределяемом общем модуле |
| [apk-00460-non-export-methods](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00460-non-export-methods.html) | Неэкспортный метод в переопределяемом общем модуле |
| [apk-00460-parameters-match](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00460-parameters-match.html) | Параметры вызываемого метода не совпадают с параметрами переопределяемой процедуры |
| [apk-00460-procedure-name-match](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00460-procedure-name-match.html) | Имя вызываемого метода не совпадает с именем переопределяемой процедуры |
| [apk-00460-redundant-code](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00460-redundant-code.html) | Лишний код в процедуре переопределяемого общего модуля |
| [apk-00460-see-comment](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00460-see-comment.html) | У вызываемого метода нет комментария «См. Модуль.Процедура» |
| [apk-00460-top-region](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00460-top-region.html) | Внешняя область, кроме «ПрограммныйИнтерфейс», в переопределяемом общем модуле |
| [apk-00487-interface-text-localization](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00487-interface-text-localization.html) | Локализация строк интерфейса |
| [apk-00505-template-lang-postfix](../../../com.e1c.v8codestyle.md/check.descriptions/ru/apk-00505-template-lang-postfix.html) | Постфикс кода основного языка в имени двоичного макета или HTML-макета |
| [apk-00506-template-encoding](../../../com.e1c.v8codestyle.md/check.descriptions/ru/apk-00506-template-encoding.html) | Кодировка, отличная от utf-8, в текстовом или HTML-макете |
| [apk-00528-command-name-length](../../../com.e1c.v8codestyle.md/check.descriptions/ru/apk-00528-command-name-length.html) | Длина названия команды больше 38 символов |
| [apk-00576-zero-document-fields](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00576-zero-document-fields.html) | Нулевые поля табличного документа |
| [apk-00616-input-history-dont-use](../../../com.e1c.v8codestyle.md/check.descriptions/ru/apk-00616-input-history-dont-use.html) | Свойство «История выбора при вводе» не равно «Не использовать» |
| [apk-00617-form-readonly-elements](../../../com.e1c.v8codestyle.form/check.descriptions/ru/apk-00617-form-readonly-elements.html) | Свойства поля формы для объектов с отключённой историей выбора при вводе |
| [apk-00714-no-you-pronoun](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00714-no-you-pronoun.html) | В сообщениях не употребляются местоимения «Вы», «Вас» и пр. |
| [apk-00715-no-exclamation-mark](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-00715-no-exclamation-mark.html) | Сообщения не должны содержать восклицательных знаков |
| [apk-01146-duplicate-pictures](../../../com.e1c.v8codestyle.md/check.descriptions/ru/apk-01146-duplicate-pictures.html) | Общие картинки с одинаковым содержимым |
| [apk-01149-file-global-methods](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-01149-file-global-methods.html) | Использование методов глобального контекста для работы с файлами |
| [apk-01167-path-separator-mask](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-01167-path-separator-mask.html) | Разделитель пути и маска всех файлов указаны вручную |
| [apk-01171-string-concat-in-loop](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-01171-string-concat-in-loop.html) | Массовая конкатенация строк в цикле |
| [apk-01179-obsolete-object-module](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-01179-obsolete-object-module.html) | Код в модуле устаревшего объекта метаданных |
| [apk-01190-update-version-format](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-01190-update-version-format.html) | Неверный формат версии в обработчике обновления ИБ |
| [apk-01192-summa-in-query](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-01192-summa-in-query.html) | Функция СУММА() с числовым операндом в запросах в текстах модулей |
| [apk-01193-dcs-sum-literal](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/apk-01193-dcs-sum-literal.html) | Поиск функции "СУММА()" в запросах в макетах СКД |
| [apk-01194-no-french-quotes](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-01194-no-french-quotes.html) | Французские кавычки «ёлочки» в интерфейсных текстах |
| [apk-01195-french-quotes-form](../../../com.e1c.v8codestyle.form/check.descriptions/ru/apk-01195-french-quotes-form.html) | Французские кавычки «ёлочки» в элементах форм |
| [apk-01196-french-quotes-md](../../../com.e1c.v8codestyle.md/check.descriptions/ru/apk-01196-french-quotes-md.html) | Французские кавычки «ёлочки» в свойствах объектов метаданных |
| [apk-01205-main-language-code](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-01205-main-language-code.html) | Код основного языка получается через Метаданные.ОсновнойЯзык |
| [apk-01214-ds-field-alias](../../../com.e1c.v8codestyle.form/check.descriptions/ru/apk-01214-ds-field-alias.html) | Псевдоним поля запроса динамического списка совпадает с именем класса объектов метаданных |
| [apk-01215-dcs-field-alias](../../../com.e1c.v8codestyle.form/check.descriptions/ru/apk-01215-dcs-field-alias.html) | Псевдоним поля запроса в макете СКД совпадает с именем класса объектов метаданных |
| [apk-01216-query-field-alias](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-01216-query-field-alias.html) | Псевдоним в тексте запроса совпадает с именем класса объектов метаданных |
| [apk-01218-common-module-variable-conflict](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-01218-common-module-variable-conflict.html) | Конфликт имени переменной и общего модуля |
| [apk-01219-cut-comments-format](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-01219-cut-comments-format.html) | Оформление вырезаемых служебных комментариев |
| [apk-01364-linux-unsupported](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/apk-01364-linux-unsupported.html) | Методы и объекты, не поддерживаемые ОС Linux |
| [background-job-execute-call](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/background-job-execute-call.html) | Вызов процедуры ФоновыеЗадания.Выполнить |
| [bad-exception-category](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/bad-exception-category.html) | Недопустимая категория исключений |
| [bad-words](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/bad-words.html) | Запрещённые слова |
| [begin-transaction](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/begin-transaction.html) | После начала транзакции отсуствует блок Попытка-Исключение |
| [bsl-canonical-pragma](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/bsl-canonical-pragma.html) | Аннотация написана канонически |
| [bsl-nstr-string-literal-format](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/bsl-nstr-string-literal-format.html) | НСтр формат строкового литерала |
| [bsl-variable-name-invalid](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/bsl-variable-name-invalid.html) | Правила образования имен переменных |
| [canonical-spelling-keywords](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/canonical-spelling-keywords.html) | Некорректное написание ключевого слова |
| [change-and-validate-instead-of-around](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/change-and-validate-instead-of-around.html) | Используется аннотация &ИзменениеИКонтроль вместо &Вместо |
| [code-after-async-call](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/code-after-async-call.html) | Код расположен после асинхронного вызова |
| [cognitive-complexity](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/cognitive-complexity.html) | Когнитивная сложность метода выше допустимой |
| [commented-code](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/commented-code.html) | Закомментированный фрагмент кода |
| [commit-transaction](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/commit-transaction.html) | Проверка нарушения схемы работы с транзакциями |
| [common-module-missing-api](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/common-module-missing-api.html) | Общий модуль должен иметь хотя бы один экспортный метод |
| [common-module-name-cached](../../../com.e1c.v8codestyle.md/check.descriptions/ru/common-module-name-cached.html) | Общий модуль с повторно используемыми значениями |
| [common-module-name-client](../../../com.e1c.v8codestyle.md/check.descriptions/ru/common-module-name-client.html) | Клиентский общий модуль должен оканчиваться на суффикс Клиент |
| [common-module-name-client-cached](../../../com.e1c.v8codestyle.md/check.descriptions/ru/common-module-name-client-cached.html) | Клиентский общий модуль с повторно используемыми значениями |
| [common-module-name-client-server](../../../com.e1c.v8codestyle.md/check.descriptions/ru/common-module-name-client-server.html) | Клиент-серверный общий модуль должен оканчиваться на суффикс КлиентСервер |
| [common-module-name-full-access](../../../com.e1c.v8codestyle.md/check.descriptions/ru/common-module-name-full-access.html) | Привилегированный общий модуль должен оканчиваться на суффикс ПолныеПрава |
| [common-module-name-global](../../../com.e1c.v8codestyle.md/check.descriptions/ru/common-module-name-global.html) | Глобальный общий модуль должен оканчиваться на суффикс Глобальный |
| [common-module-name-global-client](../../../com.e1c.v8codestyle.md/check.descriptions/ru/common-module-name-global-client.html) | Глобальный клиентский общий модуль должен оканчиваться на суффикс Глобальный без суффикса Клиент |
| [common-module-name-server-call](../../../com.e1c.v8codestyle.md/check.descriptions/ru/common-module-name-server-call.html) | Общий модуль, для которого предусмотрен вызов сервера |
| [common-module-name-server-call-cached](../../../com.e1c.v8codestyle.md/check.descriptions/ru/common-module-name-server-call-cached.html) | Общий модуль с повторно используемыми значениями |
| [common-module-name-words](../../../com.e1c.v8codestyle.md/check.descriptions/ru/common-module-name-words.html) | Нерекомендуемые слова в имени общего модуля |
| [common-module-named-self-reference](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/common-module-named-self-reference.html) | Избыточное обращение по собственному имени внутри общего модуля |
| [common-module-type](../../../com.e1c.v8codestyle.md/check.descriptions/ru/common-module-type.html) | Общий модуль имеет некорректный тип |
| [compare-with-boolean](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/compare-with-boolean.html) | Избыточное сравнение с булевым литералом |
| [configuration-data-lock-mode](../../../com.e1c.v8codestyle.md/check.descriptions/ru/configuration-data-lock-mode.html) | Режим блокировки данных конфигурации |
| [constructor-function-return-section](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/constructor-function-return-section.html) | Секция возвращаемого значения функции-конструктора данных |
| [crazy-multiline-string](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/crazy-multiline-string.html) | Строка собрана из нескольких фрагментов |
| [create-query-in-cycle](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/create-query-in-cycle.html) | Создание или выполнение запроса в цикле |
| [current-row-access](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/current-row-access.html) | Обращение к текущей строке динамического списка |
| [cyclomatic-complexity](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/cyclomatic-complexity.html) | Цикломатическая сложность метода выше допустимой |
| [data-composition-conditional-appearance-use](../../../com.e1c.v8codestyle.form/check.descriptions/ru/data-composition-conditional-appearance-use.html) | Условное оформление в формах |
| [data-composition-variant-name-default](../../../com.e1c.v8codestyle.form/check.descriptions/ru/data-composition-variant-name-default.html) | Проверка имени варианта отчета |
| [data-exchange-load](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/data-exchange-load.html) | Проверка ОбменДанными.Загрузка в обработчике события |
| [db-object-anyref-type](../../../com.e1c.v8codestyle.md/check.descriptions/ru/db-object-anyref-type.html) | Реквизиты составного типа, такие как ЛюбаяСсылка и аналогичные |
| [db-object-max-number-length](../../../com.e1c.v8codestyle.md/check.descriptions/ru/db-object-max-number-length.html) | Превышена максимальная длина числовых данных (31 знак) |
| [db-object-ref-non-ref-type](../../../com.e1c.v8codestyle.md/check.descriptions/ru/db-object-ref-non-ref-type.html) | Реквизиты составного типа |
| [deleting-collection-item](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/deleting-collection-item.html) | Удаление элемента при обходе коллекции |
| [deny-incomplete-values](../../../com.e1c.v8codestyle.md/check.descriptions/ru/deny-incomplete-values.html) | Запрет незаполненных значений у измерений регистров |
| [deprecated-attributes-8312](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/deprecated-attributes-8312.html) | Устаревшие свойства диаграмм до 8.3.12 |
| [deprecated-current-date](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/deprecated-current-date.html) | Использование устаревшего метода «ТекущаяДата» |
| [deprecated-find](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/deprecated-find.html) | Использование устаревшего метода «Найти» |
| [deprecated-method-call](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/deprecated-method-call.html) | Устаревшее свойство платформы |
| [deprecated-procedure-outside-deprecated-region](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/deprecated-procedure-outside-deprecated-region.html) | Устаревшая процедура (функция) расположена вне области "УстаревшиеПроцедурыИФункции" |
| [disable-safe-mode](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/disable-safe-mode.html) | Отключение безопасного режима |
| [doc-comment-collection-item-type](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/doc-comment-collection-item-type.html) | Тип коллекций в документирующем комментарии содержит тип элемента коллекции |
| [doc-comment-complex-type-with-link](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/doc-comment-complex-type-with-link.html) | Поле документирующего комментария использует объявление сложного типа вместо ссылки на тип |
| [doc-comment-description-ends-on-dot](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/doc-comment-description-ends-on-dot.html) | Многострочное описание документирующего комментария оканчивается на точку |
| [doc-comment-export-function-return-section](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/doc-comment-export-function-return-section.html) | Секция возвращаемого значения документирующего комментария для экспортной функции |
| [doc-comment-export-procedure-description-section](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/doc-comment-export-procedure-description-section.html) | Документирующий комментарий не содержит секцию "Описание" для экспортной процедуры (функции) |
| [doc-comment-field-in-description-suggestion](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/doc-comment-field-in-description-suggestion.html) | Многострочное описание документирующего комментария содержит определение поля |
| [doc-comment-field-name](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/doc-comment-field-name.html) | Поле документирующего комментария является корректным именем |
| [doc-comment-field-type](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/doc-comment-field-type.html) | Поле документирующего комментария не имеет определения типа |
| [doc-comment-field-type-strict](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/doc-comment-field-type-strict.html) | Поле документирующего комментария имеет описание типа |
| [doc-comment-parameter-in-description-suggestion](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/doc-comment-parameter-in-description-suggestion.html) | Многострочное описание документирующего комментария содержит определение параметра |
| [doc-comment-parameter-section](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/doc-comment-parameter-section.html) | В секции параметров документирующего комментария пропущено определение параметра |
| [doc-comment-procedure-return-section](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/doc-comment-procedure-return-section.html) | Документирующий комментарий содежрит секцию возвращаемого значения для процедуры |
| [doc-comment-redundant-parameter-section](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/doc-comment-redundant-parameter-section.html) | Секция параметров документирующего комментария избыточная |
| [doc-comment-ref-link](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/doc-comment-ref-link.html) | Ссылка документирующего комментария на существующий объект |
| [doc-comment-return-section-type](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/doc-comment-return-section-type.html) | Секция возвращаемого значения документирующего комментария содержит корректные типы |
| [doc-comment-type](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/doc-comment-type.html) | Определение типа документирующего комментария |
| [doc-comment-use-minus](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/doc-comment-use-minus.html) | Использование только дефис-минуса в документирующем комментарии |
| [document-post-in-privileged-mode](../../../com.e1c.v8codestyle.md/check.descriptions/ru/document-post-in-privileged-mode.html) | В документе, предполагающем проведение, не установлен флаг "Привилегированный режим при проведении / отмене проведения" |
| [dont-use-modality-mode](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/dont-use-modality-mode.html) | Checks dont use modality call in dont use modality mode. |
| [double-negatives](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/double-negatives.html) | Двойные отрицания |
| [duplicate-region](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/duplicate-region.html) | Повторяющиеся разделы модуля |
| [duplicate-string-literal](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/duplicate-string-literal.html) | Повторяющийся строковый литерал |
| [duplicated-insertion-into-collection](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/duplicated-insertion-into-collection.html) | Повторное добавление/вставка значений в коллекцию |
| [dynamic-access-method-not-found](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/dynamic-access-method-not-found.html) | Метод в объекте не найден |
| [empty-code-block](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/empty-code-block.html) | Пустой блок кода |
| [empty-except-statement](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/empty-except-statement.html) | Конструкция "Попытка...Исключение...КонецПопытки" не содержит кода в исключении |
| [empty-statement](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/empty-statement.html) | Пустой оператор |
| [event-handler-boolean-param](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/event-handler-boolean-param.html) | Использование булевого параметра обработчика события |
| [event-handler-invalid-signature](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/event-handler-invalid-signature.html) | Неверная сигнатура обработчика события |
| [excessive-auto-test-check](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/excessive-auto-test-check.html) | Устаревшая проверка АвтоТест |
| [export-method-in-command-form-module](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/export-method-in-command-form-module.html) | Ограничения на использование экспортных процедур и функций в модуле команд и форм |
| [export-procedure-missing-comment](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/export-procedure-missing-comment.html) | Отсутствует комментарий к экспортной процедуре (функции) |
| [extension-md-object-prefix](../../../com.e1c.v8codestyle.md/check.descriptions/ru/extension-md-object-prefix.html) | У имени объекта отсутствует префикс расширения |
| [extension-method-prefix](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/extension-method-prefix.html) | У метода отсутствует префикс расширения |
| [extension-method-visible-mode](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/extension-method-visible-mode.html) | У метода в расширении модуля та же видимость, что и оригинального метода |
| [extension-variable-prefix](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/extension-variable-prefix.html) | У имени переменной отсутствует префикс расширения |
| [external-app-starting](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/external-app-starting.html) | Аудит запуска внешних приложений |
| [extra-commas](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/extra-commas.html) | Лишняя запятая в списке параметров вызова |
| [file-system-access](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/file-system-access.html) | Аудит доступа к файловой системе |
| [fill-check-processing-properties-array-modification](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/fill-check-processing-properties-array-modification.html) | Обработчик события ОбработкаПроверкиЗаполнения |
| [find-rows-server](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/find-rows-server.html) | Проверка использования функции НайтиСтроки вызывать только на сервере. |
| [forbidden-metadata-name](../../../com.e1c.v8codestyle.md/check.descriptions/ru/forbidden-metadata-name.html) | Запрещённые имена метаданных |
| [form-commands-single-action-handler](../../../com.e1c.v8codestyle.form/check.descriptions/ru/form-commands-single-action-handler.html) | У каждого действия команды должна быть назначена своя процедура-обработчик |
| [form-context-server-call-in-event-handler](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/form-context-server-call-in-event-handler.html) | Контекстный серверный вызов в обработчике события формы |
| [form-data-by-value-to-server](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/form-data-by-value-to-server.html) | Передача данных формы по значению на сервер |
| [form-dynamic-list-item-title](../../../com.e1c.v8codestyle.form/check.descriptions/ru/form-dynamic-list-item-title.html) | Пустой заголовок для колонок динамического списка |
| [form-item-visible-settings-by-roles](../../../com.e1c.v8codestyle.form/check.descriptions/ru/form-item-visible-settings-by-roles.html) | Использована ролевая настройка видимости (редактирования, использования) для элемента формы |
| [form-items-single-event-handler](../../../com.e1c.v8codestyle.form/check.descriptions/ru/form-items-single-event-handler.html) | У каждого события должна быть назначена своя процедура-обработчик |
| [form-list-field-ref-not-added](../../../com.e1c.v8codestyle.form/check.descriptions/ru/form-list-field-ref-not-added.html) | Реквизит "Ссылка" динамического списка не выведен в таблицу на форме |
| [form-list-ref-use-always-flag-disabled](../../../com.e1c.v8codestyle.form/check.descriptions/ru/form-list-ref-use-always-flag-disabled.html) | У реквизита "Ссылка" динамического списка выключен признак "Использовать всегда" |
| [form-list-ref-user-visibility-enabled](../../../com.e1c.v8codestyle.form/check.descriptions/ru/form-list-ref-user-visibility-enabled.html) | У поля "Ссылка" таблицы динамического списка не отключена пользовательская видимость |
| [form-module-missing-pragma](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/form-module-missing-pragma.html) | Всегда использовать директивы компиляции в модуле формы |
| [form-module-pragma](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/form-module-pragma.html) | Использование директив компиляции модуля формы |
| [form-row-activation-wait-handler](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/form-row-activation-wait-handler.html) | Однократный обработчик ожидания в обработчике ПриАктивизацииСтроки |
| [form-self-reference](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/form-self-reference.html) | Использование устаревшего псевдонима |
| [function-out-parameter](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/function-out-parameter.html) | Выходные параметры функций |
| [function-return-value-type](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/function-return-value-type.html) | Функция возвращает типизированное значение |
| [function-returns-same-primitive](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/function-returns-same-primitive.html) | Функция возвращает один примитив |
| [function-should-have-return](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/function-should-have-return.html) | Функция должна содержать возврат |
| [functional-option-privileged-get-mode](../../../com.e1c.v8codestyle.md/check.descriptions/ru/functional-option-privileged-get-mode.html) | В функциональной опции не установлен флаг "Привилегированный режим при получении" |
| [hierarchical-list-initial-tree-display](../../../com.e1c.v8codestyle.form/check.descriptions/ru/hierarchical-list-initial-tree-display.html) | Ограничения при использовании динамических списков |
| [identical-expressions](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/identical-expressions.html) | Одинаковые выражения слева и справа от оператора |
| [if-condition-complexity](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/if-condition-complexity.html) | Сложное условие в операторе «Если» |
| [if-else-duplicated-code-block](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/if-else-duplicated-code-block.html) | Повторяющиеся блоки кода в операторе «Если» |
| [if-else-duplicated-condition](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/if-else-duplicated-condition.html) | Повторяющееся условие в операторе «Если» |
| [if-else-if-ends-with-else](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/if-else-if-ends-with-else.html) | Цепочка Если/ИначеЕсли без Иначе |
| [incorrect-line-break](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/incorrect-line-break.html) | Неправильный перенос выражения |
| [incorrect-use-of-str-template](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/incorrect-use-of-str-template.html) | Неверное использование СтрШаблон |
| [input-field-list-choice-mode](../../../com.e1c.v8codestyle.form/check.descriptions/ru/input-field-list-choice-mode.html) | В полях форм со списками выбора следует всегда устанавливать свойство **РежимВыбораИзСписка** в значение Истина |
| [internet-access](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/internet-access.html) | Аудит обращения к интернет-ресурсам |
| [invocation-form-event-handler](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/invocation-form-event-handler.html) | Программный вызов обработчика события формы |
| [invocation-parameter-type-intersect](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/invocation-parameter-type-intersect.html) | Вызываемый тип пересекается с типом параметра |
| [join-with-virtual-table](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/join-with-virtual-table.html) | Соединение с виртуальной таблицей |
| [latin-and-cyrillic-symbol-in-word](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/latin-and-cyrillic-symbol-in-word.html) | Смешение латиницы и кириллицы в слове |
| [line-length](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/line-length.html) | Длина строки |
| [link-part-comment-space](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/link-part-comment-space.html) | Пробел в описании метода перед ссылкой |
| [lock-out-of-try](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/lock-out-of-try.html) | Вызов "Заблокировать()" находится вне попытки |
| [magic-date](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/magic-date.html) | Магическая дата |
| [magic-number](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/magic-number.html) | Магическое число |
| [manager-module-named-self-reference](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/manager-module-named-self-reference.html) | Избыточное обращение по собственному имени внутри модуля менеджера |
| [md-list-object-presentation](../../../com.e1c.v8codestyle.md/check.descriptions/ru/md-list-object-presentation.html) | Не заполнено ни представление объекта, ни представление списка |
| [md-object-attribute-comment-incorrect-type](../../../com.e1c.v8codestyle.md/check.descriptions/ru/md-object-attribute-comment-incorrect-type.html) | Реквизит «Комментарий» у документов |
| [md-object-attribute-comment-not-exist](../../../com.e1c.v8codestyle.md/check.descriptions/ru/md-object-attribute-comment-not-exist.html) | Документ не имеет реквизита "Комментарий" |
| [md-standard-attribute-synonym-empty](../../../com.e1c.v8codestyle.md/check.descriptions/ru/md-standard-attribute-synonym-empty.html) | Не задан синоним стандартного реквизита "Родитель" или "Владелец". |
| [mdo-name-length](../../../com.e1c.v8codestyle.md/check.descriptions/ru/mdo-name-length.html) | Длина имени объекта метаданных |
| [mdo-ru-name-unallowed-letter](../../../com.e1c.v8codestyle.md/check.descriptions/ru/mdo-ru-name-unallowed-letter.html) | Проверка наличия буквы "ё" в имени, синониме или комментарии объекта метаданных |
| [mdo-scheduled-job-description](../../../com.e1c.v8codestyle.md/check.descriptions/ru/mdo-scheduled-job-description.html) | Задано наименование предопределенного регламентного задания |
| [method-isinrole-role-exist](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/method-isinrole-role-exist.html) | Обращение к несуществующей роли |
| [method-optional-parameter-before-required](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/method-optional-parameter-before-required.html) | Необязательные параметры процедуры/функции расположены перед обязательными |
| [method-param-value-type](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/method-param-value-type.html) | Параметр метода имеет тип |
| [method-semicolon-extra](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/method-semicolon-extra.html) | Лишняя точка с запятой в конце объявления метода |
| [method-size](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/method-size.html) | Размер метода |
| [method-too-many-params](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/method-too-many-params.html) | Метод содержит слишком много параметров |
| [missed-required-parameter](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/missed-required-parameter.html) | Пустой обязательный аргумент |
| [missing-event-subscription-handler](../../../com.e1c.v8codestyle.md/check.descriptions/ru/missing-event-subscription-handler.html) | Обработчик подписки требует серверного модуля |
| [missing-space](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/missing-space.html) | Отсутствует пробел |
| [missing-temp-storage-deletion](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/missing-temp-storage-deletion.html) | Отсутствует удаление из временного хранилища |
| [missing-temporary-file-deletion](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/missing-temporary-file-deletion.html) | Отсутствует удаление временного файла после использования. |
| [missing-variables-description](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/missing-variables-description.html) | Переменная модуля без описания |
| [module-accessibility-at-client](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/module-accessibility-at-client.html) | Метод или переменная доступны НаКлиенте |
| [module-attachable-event-handler-name](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/module-attachable-event-handler-name.html) | Имя подключаемого обработчка события |
| [module-consecutive-blank-lines](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/module-consecutive-blank-lines.html) | Проверка максимального количства пустых строк |
| [module-empty-method](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/module-empty-method.html) | Проверка пустых методов |
| [module-region-empty](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/module-region-empty.html) | Область пустая |
| [module-self-reference](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/module-self-reference.html) | Избыточное использование псевдонима "ЭтотОбъект" |
| [module-structure-event-regions](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/module-structure-event-regions.html) | Раздел «Обработчики событий» содержит только методы являющиеся обработчиками событий |
| [module-structure-form-event-regions](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/module-structure-form-event-regions.html) | Проверяет регион обработчиков событий формы |
| [module-structure-init-code-in-region](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/module-structure-init-code-in-region.html) | Раздел инициализации содержит код инициализации |
| [module-structure-method-in-regions](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/module-structure-method-in-regions.html) | Проверяет что метод находится в области |
| [module-structure-top-region](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/module-structure-top-region.html) | Стандартные области структуры модуля верхнего уровня |
| [module-structure-var-in-region](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/module-structure-var-in-region.html) | Раздел описания переменных |
| [module-undefined-function](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/module-undefined-function.html) | Функция не определена |
| [module-undefined-method](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/module-undefined-method.html) | Метод не определен |
| [module-undefined-variable](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/module-undefined-variable.html) | Переменная не определена |
| [module-unused-local-variable](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/module-unused-local-variable.html) | Проверка неиспользуемых локальных переменных |
| [module-unused-method](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/module-unused-method.html) | Проверка неиспользуемых методов |
| [multilingual-string-has-all-declared-languages](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/multilingual-string-has-all-declared-languages.html) | НСтр должна содержать все заявленные языки |
| [multilingual-string-using-with-template](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/multilingual-string-using-with-template.html) | Частично локализованная НСтр используется в СтрШаблон |
| [nested-constructors-in-structure-declaration](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/nested-constructors-in-structure-declaration.html) | Вложенные конструкторы при объявлении структуры |
| [nested-function-in-parameters](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/nested-function-in-parameters.html) | Инициализация параметров методов и конструкторов вызовом вложенных методов |
| [nested-statements](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/nested-statements.html) | Слишком большая вложенность операторов |
| [nested-ternary-operator](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/nested-ternary-operator.html) | Вложенный тернарный оператор |
| [new-color](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/new-color.html) | Использование конструкции "Новый Цвет" |
| [new-font](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/new-font.html) | Использование конструкции "Новый Шрифт" |
| [not-support-goto-operator-webclient](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/not-support-goto-operator-webclient.html) | Ограничение на использование оператора Перейти |
| [notify-call-after-object-change](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/notify-call-after-object-change.html) | Обновление списков при интерактивных действиях пользователя |
| [notify-call-in-after-write-event](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/notify-call-in-after-write-event.html) | Обновление списков при интерактивных действиях пользователя |
| [notify-description-to-server-procedure](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/notify-description-to-server-procedure.html) | Описание оповещения на серверную процедуру |
| [o-s-users-method](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/o-s-users-method.html) | Использование метода ПользователиОС |
| [object-module-export-variable](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/object-module-export-variable.html) | Использование переменных в программных модулях |
| [one-statement-per-line](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/one-statement-per-line.html) | Одно выражение в одной строке |
| [optional-form-parameter-access](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/optional-form-parameter-access.html) | Обращение к опциональному параметру формы |
| [property-return-type](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/property-return-type.html) | Свойство объекта имеет тип возвращаемого значения |
| [public-method-caching](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/public-method-caching.html) | Проверка кэширования программного интерфейса |
| [ql-assign-alias-fields](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/ql-assign-alias-fields.html) | ql-assign-alias-fields |
| [ql-camel-case-string-literal](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/ql-camel-case-string-literal.html) | Строковый литерал в запросе содержит не КемелКейс контент |
| [ql-cast-to-max-number](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/ql-cast-to-max-number.html) | Выражение к максимальному числу в запросе |
| [ql-composite-reference-dereference](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/ql-composite-reference-dereference.html) | Разыменование составной ссылки в запросе |
| [ql-constants-in-binary-operation](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/ql-constants-in-binary-operation.html) | В запросе в бинарной операции используются константные значения или параметры. |
| [ql-fields-from-joins-without-isnull](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/ql-fields-from-joins-without-isnull.html) | Поле внешнего соединения без ЕСТЬNULL |
| [ql-full-outer-join](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/ql-full-outer-join.html) | ql-full-outer-join |
| [ql-join-to-sub-query](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/ql-join-to-sub-query.html) | Соединение запроса с подзапросом |
| [ql-like-expression-with-field](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/ql-like-expression-with-field.html) | В качестве правого операнда операции сравнения "ПОДОБНО" указано поле таблицы. |
| [ql-logical-or-in-join](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/ql-logical-or-in-join.html) | Логическое ИЛИ в условиях соединений |
| [ql-logical-or-in-where](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/ql-logical-or-in-where.html) | ql-logical-or-in-where |
| [ql-ref-overuse](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/ql-ref-overuse.html) | Избыточное использование "Ссылка" в запросе |
| [ql-temp-table-index](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/ql-temp-table-index.html) | Временная таблица должна содержать индексы |
| [ql-using-for-update](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/ql-using-for-update.html) | Запрос содержит конструкцию "ДЛЯ ИЗМЕНЕНИЯ" |
| [ql-virtual-table-filters](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/ql-virtual-table-filters.html) | Отбор виртуальной таблицы должен быть в параметрах |
| [query-in-loop](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/query-in-loop.html) | Запрос в цикле |
| [reading-attribute-from-database](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/reading-attribute-from-database.html) | Чтение отдельного реквизита объекта из базы данных |
| [redundant-export-method](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/redundant-export-method.html) | Тексты модулей конфигурации не должны содержать неиспользуемые экспортные процедуры и функции. |
| [register-resource-precision](../../../com.e1c.v8codestyle.md/check.descriptions/ru/register-resource-precision.html) | Длина ресурса регистра накопления или бухгалтерии |
| [reserved-parameter-names](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/reserved-parameter-names.html) | Зарезервированные имена параметров |
| [restriction-execute-external-code](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/restriction-execute-external-code.html) | Ограничение на выполнение «внешнего» кода |
| [restriction-execute-external-component-code](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/restriction-execute-external-component-code.html) | Ограничение на выполнение «внешнего» кода |
| [rewrite-method-parameter](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/rewrite-method-parameter.html) | Перезапись параметров метода |
| [right-active-users](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-active-users.html) | Право установлено: Активные пользователи |
| [right-administration](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-administration.html) | Право установлено: Администрирование |
| [right-all-functions-mode](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-all-functions-mode.html) | Право установлено: Режим "Все функции" |
| [right-configuration-extensions-administration](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-configuration-extensions-administration.html) | Право установлено: Администрирование расширений конфигурации |
| [right-data-administration](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-data-administration.html) | Право установлено: Администрирование данных |
| [right-delete](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-delete.html) | Установлено право "Удаление" |
| [right-exclusive-mode](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-exclusive-mode.html) | Право установлено: Монопольный режим |
| [right-interactive-clear-deletion-mark-predefined-data](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-interactive-clear-deletion-mark-predefined-data.html) | Установлено право "ИнтерактивноеСнятиеПометкиУдаленияПредопределенныхДанных" |
| [right-interactive-delete](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-interactive-delete.html) | Установлено право "ИнтерактивноеУдаление" |
| [right-interactive-delete-marked-predefined-data](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-interactive-delete-marked-predefined-data.html) | Установлено право "ИнтерактивноеУдалениеПомеченныхПредопределенныхДанных" |
| [right-interactive-delete-predefined-data](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-interactive-delete-predefined-data.html) | Установлено право "ИнтерактивноеУдалениеПредопределенныхДанных" |
| [right-interactive-open-external-data-processors](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-interactive-open-external-data-processors.html) | Право установлено: Интерактивное открытие внешних обработок |
| [right-interactive-open-external-reports](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-interactive-open-external-reports.html) | Право установлено: Интерактивное открытие внешних отчетов |
| [right-interactive-set-deletion-mark-predefined-data](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-interactive-set-deletion-mark-predefined-data.html) | Установлено право "ИнтерактивноеПометкаУдаленияПредопределенныхДанных" |
| [right-output-to-printer-file-clipboard](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-output-to-printer-file-clipboard.html) | Право установлено: Вывод |
| [right-save-user-data](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-save-user-data.html) | Право установлено: Сохранение данных пользователя |
| [right-set-permissions-for-new-objects](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-set-permissions-for-new-objects.html) | Флажок «Устанавливать права для новых объектов» допустим только у роли полных прав |
| [right-start-automation](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-start-automation.html) | Право установлено: Automation |
| [right-start-external-connection](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-start-external-connection.html) | Право установлено: Внешнее соединение |
| [right-start-thick-client](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-start-thick-client.html) | Право установлено: Толстый клиент |
| [right-start-thin-client](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-start-thin-client.html) | Право установлено: Тонкий клиент |
| [right-start-web-client](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-start-web-client.html) | Право установлено: Веб-клиент |
| [right-update-database-configuration](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-update-database-configuration.html) | Право установлено: Обновление конфигурации базы данных |
| [right-view-event-log](../../../com.e1c.v8codestyle.right/check.descriptions/ru/right-view-event-log.html) | Право установлено: Журнал регистрации |
| [role-right-has-rls](../../../com.e1c.v8codestyle.right/check.descriptions/ru/role-right-has-rls.html) | Право роли содержит текст ограничения доступа (RLS) |
| [rollback-transaction](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/rollback-transaction.html) | Проверка нарушения схемы работы с транзакциями |
| [same-metadata-object-and-child-names](../../../com.e1c.v8codestyle.md/check.descriptions/ru/same-metadata-object-and-child-names.html) | Имя поля метаданных совпадает с именем владельца |
| [scheduled-job-handler](../../../com.e1c.v8codestyle.md/check.descriptions/ru/scheduled-job-handler.html) | Контракт обработчика регламентного задания |
| [scheduled-job-periodicity-too-short](../../../com.e1c.v8codestyle.md/check.descriptions/ru/scheduled-job-periodicity-too-short.html) | Периодичность выполнения регламентного задания меньше одной минуты. |
| [secure-password-storage](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/secure-password-storage.html) | Проверка использования безопасного хранилища для паролей |
| [security-software-call](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/security-software-call.html) | Безопасность программного обеспечения, вызываемого через открытые интерфейсы |
| [select-top-without-order-by](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/select-top-without-order-by.html) | ПЕРВЫЕ без УПОРЯДОЧИТЬ ПО |
| [self-assign](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/self-assign.html) | Присвоение переменной самой себе |
| [self-insertion](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/self-insertion.html) | Вставка коллекции в саму себя |
| [semicolon-missing](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/semicolon-missing.html) | Отсутствие точки с запятой в конце оператора |
| [server-calls-in-form-events](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/server-calls-in-form-events.html) | Серверный вызов в событии формы |
| [server-execution-safe-mode](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/server-execution-safe-mode.html) | Отсутствует включение безопасного режима перед вызовом метода "Выполнить" или "Вычислить" |
| [set-privileged-mode](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/set-privileged-mode.html) | Аудит использования привилегированного режима |
| [several-compiler-directives](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/several-compiler-directives.html) | Несколько директив компиляции |
| [space-at-start-comment](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/space-at-start-comment.html) | Пробел в начале комментария |
| [statement-type-change](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/statement-type-change.html) | Утверждение меняет тип |
| [string-literal-type-annotation-invalid-place](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/string-literal-type-annotation-invalid-place.html) | Теги размещены неправильно, внутри конструкции языка |
| [structure-constructor-too-many-keys](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/structure-constructor-too-many-keys.html) | Конструктор структуры содержит слишком много ключей |
| [structure-constructor-value-type](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/structure-constructor-value-type.html) | Типизация значений в конструкторе структуры |
| [structure-key-modification](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/structure-key-modification.html) | Модификация ключа структуры вне функции-конструктора |
| [subsystem-synonym-too-long](../../../com.e1c.v8codestyle.md/check.descriptions/ru/subsystem-synonym-too-long.html) | Длина названия раздела превышает 35 символов |
| [temp-files-dir](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/temp-files-dir.html) | Аудит использования каталога временных файлов |
| [ternary-operator-usage](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/ternary-operator-usage.html) | Использование тернарного оператора |
| [timeouts-in-external-resources](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/timeouts-in-external-resources.html) | Таймауты при работе с внешними ресурсами |
| [too-many-returns](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/too-many-returns.html) | Слишком много возвратов |
| [transferring-parameters-between-client-and-server](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/transferring-parameters-between-client-and-server.html) | Передача параметров между клиентом и сервером |
| [try-number](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/try-number.html) | Преобразование в число внутри Попытки |
| [typed-value-adding-to-untyped-collection](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/typed-value-adding-to-untyped-collection.html) | Добавление типизированного значения в не типизированную коллекцию |
| [unary-plus-in-concatenation](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/unary-plus-in-concatenation.html) | Унарный плюс в конкатенации |
| [unavailable-member-call](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/unavailable-member-call.html) | Категория ошибки недоступна при заданной совместимости |
| [union-all](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/union-all.html) | ОБЪЕДИНИТЬ без ВСЕ |
| [unknown-form-parameter-access](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/unknown-form-parameter-access.html) | Обращение к несуществующему параметру формы |
| [unreachable-code](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/unreachable-code.html) | Недостижимый код после выхода из цикла или Перехода |
| [unsafe-find-by-code](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/unsafe-find-by-code.html) | Небезопасный поиск по коду |
| [unsafe-password-ib-storage](../../../com.e1c.v8codestyle.md/check.descriptions/ru/unsafe-password-ib-storage.html) | Небезопасное хранение паролей в информационной базе |
| [unsafe-safe-mode-method-call](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/unsafe-safe-mode-method-call.html) | Небезопасное булево использование БезопасныйРежим |
| [unused-parameters](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/unused-parameters.html) | Неиспользуемый параметр метода |
| [up-1068-unreachable-code](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/up-1068-unreachable-code.html) | Недостижимый код |
| [up-1353-form-parameters-param](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/up-1353-form-parameters-param.html) | Параметр метода модуля формы имеет имя «Параметры» |
| [up-1354-param-matches-attribute](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/up-1354-param-matches-attribute.html) | Имя параметра метода модуля объекта совпадает с именем реквизита или табличной части |
| [up-632-dfio-not-in-public](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/up-632-dfio-not-in-public.html) | Область «ДляВызоваИзДругихПодсистем» не входит в область «ПрограммныйИнтерфейс» |
| [up-633-dfio-no-consumer](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/up-633-dfio-no-consumer.html) | В области «ДляВызоваИзДругихПодсистем» не указана подсистема-потребитель |
| [up-634-dfio-nonexistent-subsystem](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/up-634-dfio-nonexistent-subsystem.html) | Несуществующая подсистема в комментарии области «ДляВызоваИзДругихПодсистем» |
| [up-644-command-view-rights](../../../com.e1c.v8codestyle.right/check.descriptions/ru/up-644-command-view-rights.html) | Ни в одной роли нет права на просмотр команды |
| [up-645-command-view-without-read](../../../com.e1c.v8codestyle.right/check.descriptions/ru/up-645-command-view-without-read.html) | Есть право на просмотр команды, но нет прав на чтение или просмотр объекта |
| [up-646-command-read-without-view](../../../com.e1c.v8codestyle.right/check.descriptions/ru/up-646-command-read-without-view.html) | Есть право на чтение или просмотр объекта, но нет права на просмотр команды |
| [up-701-required-roles](../../../com.e1c.v8codestyle.md/check.descriptions/ru/up-701-required-roles.html) | Отсутствует обязательная роль |
| [up-710-empty-tooltip](../../../com.e1c.v8codestyle.md/check.descriptions/ru/up-710-empty-tooltip.html) | Не заполнена всплывающая подсказка |
| [up-722-ext-presentation-equals-object](../../../com.e1c.v8codestyle.md/check.descriptions/ru/up-722-ext-presentation-equals-object.html) | Расширенное представление объекта совпадает с представлением объекта |
| [up-725-ext-presentation-equals-list](../../../com.e1c.v8codestyle.md/check.descriptions/ru/up-725-ext-presentation-equals-list.html) | Расширенное представление списка совпадает с представлением списка |
| [up-746-nstr-syntax](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/up-746-nstr-syntax.html) | Синтаксис локализованной строки функции НСтр |
| [up-747-nstr-unprintable-chars](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/up-747-nstr-unprintable-chars.html) | Локализуемая строка начинается или заканчивается непечатаемым символом |
| [up-757-lock-without-lock-call](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/up-757-lock-without-lock-call.html) | Блокировка данных создана, но не заблокирована |
| [up-765-explicit-color](../../../com.e1c.v8codestyle.form/check.descriptions/ru/up-765-explicit-color.html) | Конкретное значение цвета в элементах формы |
| [up-768-obsolete-refs-missing](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/up-768-obsolete-refs-missing.html) | Устаревшая процедура (функция) ссылается на несуществующую процедуру (функцию) |
| [up-769-obsolete-refs-obsolete](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/up-769-obsolete-refs-obsolete.html) | Устаревшая процедура (функция) ссылается на другую устаревшую процедуру (функцию) |
| [up-781-notify-handler-nonexistent](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/up-781-notify-handler-nonexistent.html) | Несуществующая процедура в параметре обработчика оповещения |
| [usage-write-log-event](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/usage-write-log-event.html) | Полнота записи в журнал регистрации |
| [use-goto-operator](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/use-goto-operator.html) | Используется оператор Перейти |
| [use-less-for-each](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/use-less-for-each.html) | Неиспользуемый итератор Для Каждого |
| [use-non-recommended-method](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/use-non-recommended-method.html) | Использование не рекомендуемых методов |
| [use-system-information](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/use-system-information.html) | Аудит использования системной информации |
| [useless-ternary-operator](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/useless-ternary-operator.html) | Бесполезный тернарный оператор |
| [using-find-element-by-string](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/using-find-element-by-string.html) | Поиск элемента по литералу |
| [using-form-data-to-value](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/using-form-data-to-value.html) | Использование РеквизитФормыВЗначение и ДанныеФормыВЗначение |
| [using-hardcode-network-address](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/using-hardcode-network-address.html) | Хранение ip-адресов в коде |
| [using-hardcode-path](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/using-hardcode-path.html) | Хранение путей к файлам в коде |
| [using-hardcode-secret-information](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/using-hardcode-secret-information.html) | Хранение конфиденциальной информации в коде |
| [using-isinrole](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/using-isinrole.html) | Использован метод "РольДоступна" |
| [using-modal-windows](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/using-modal-windows.html) | Использование модальных окон |
| [using-service-tag](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/using-service-tag.html) | Служебные теги в комментариях |
| [using-synchronous-calls](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/using-synchronous-calls.html) | Использование синхронных вызовов |
| [variable-value-type](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/variable-value-type.html) | Переменная имеет тип значения |
| [virtual-table-call-without-parameters](../../../com.e1c.v8codestyle.ql/check.descriptions/ru/virtual-table-call-without-parameters.html) | Вызов виртуальной таблицы без параметров |
| [web-service-name](../../../com.e1c.v8codestyle.md/check.descriptions/ru/web-service-name.html) | Некорректное имя сервиса |
| [wrong-data-path-for-form-elements](../../../com.e1c.v8codestyle.form/check.descriptions/ru/wrong-data-path-for-form-elements.html) | У элемента формы не указан путь к данным |
| [wrong-http-service-handler](../../../com.e1c.v8codestyle.md/check.descriptions/ru/wrong-http-service-handler.html) | Контракт обработчика HTTP-сервиса |
| [wrong-use-function-proceed-with-call](../../../com.e1c.v8codestyle.bsl/check.descriptions/ru/wrong-use-function-proceed-with-call.html) | Некорректное использование функции ПродолжитьВызов() |
| [wrong-web-service-handler](../../../com.e1c.v8codestyle.md/check.descriptions/ru/wrong-web-service-handler.html) | Отсутствующий обработчик операции Web-сервиса |
