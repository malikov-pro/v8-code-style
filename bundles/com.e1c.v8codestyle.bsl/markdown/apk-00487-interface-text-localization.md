# Interface text localization

Do not use a localized `НСтр()` string as a logical condition: the result
depends on the current language. A localized string must contain localizable
characters, not only punctuation or digits.

## Incorrect

```bsl
Если НСтр("ru = 'Да'") = "Да" Тогда
	// ...
КонецЕсли;
```

```bsl
Текст = НСтр("ru = '123'");
```

## Correct

```bsl
Если ЭтоДа Тогда
	// ...
КонецЕсли;
```

```bsl
Текст = НСтр("ru = 'Текст сообщения'");
```

## Notes

- Narrow port of the APK check АПК_00487 (standard 764).
