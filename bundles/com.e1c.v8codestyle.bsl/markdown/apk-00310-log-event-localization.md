# Log event localization

The event name and comment of `ЗаписьЖурналаРегистрации()` must be localized
with `НСтр()`, and the event name must not contain an extra space after a dot.

## Incorrect

```bsl
ЗаписьЖурналаРегистрации("Ошибка. Обмен", УровеньЖурналаРегистрации.Ошибка, , , "Ошибка обмена");
```

## Correct

```bsl
ЗаписьЖурналаРегистрации(НСтр("ru = 'Ошибка.Обмен'"), УровеньЖурналаРегистрации.Ошибка, , , НСтр("ru = 'Ошибка обмена'"));
```

## Notes

- Narrow port of the APK check АПК_00310 (standard 784): event names and
  comments passed through variables/functions are not analyzed.
