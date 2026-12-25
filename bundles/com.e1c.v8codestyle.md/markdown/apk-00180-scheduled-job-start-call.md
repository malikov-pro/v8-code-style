# Call of ПриНачалеВыполненияРегламентногоЗадания in a scheduled job handler

The handler procedure of a scheduled job must start with a call of
`ОбщегоНазначения.ПриНачалеВыполненияРегламентногоЗадания()` with an argument
so that the platform does not run two copies of the same job.

## Incorrect

```bsl
Процедура МоёЗадание() Экспорт
	// job work
КонецПроцедуры
```

## Correct

```bsl
Процедура МоёЗадание(РегламентноеЗадание) Экспорт
	ОбщегоНазначения.ПриНачалеВыполненияРегламентногоЗадания(РегламентноеЗадание);
	// job work
КонецПроцедуры
```

## See also

- Standard 540
