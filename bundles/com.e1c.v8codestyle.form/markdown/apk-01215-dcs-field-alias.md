# Query field alias in a data composition schema template matches a metadata object class name

Query field aliases in data composition schema templates must be meaningful
domain terms, not metadata object class names such as `Catalog`, `Document`,
`Справочник` or `Документ`.

## Incorrect

```bsl
ВЫБРАТЬ
	Товары.Ссылка КАК Справочник
ИЗ
	Справочник.Товары КАК Товары
```

## Correct

```bsl
ВЫБРАТЬ
	Товары.Ссылка КАК Товар
ИЗ
	Справочник.Товары КАК Товары
```

## See also

- Standard 758
