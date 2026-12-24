# Form item has no data path

A form field or table without a data path displays no value. Set the data path
for each form field and table.

## Incorrect

A form field or table without `dataPath`.

```xml
<items xsi:type="form:FormField">
  <name>FieldWithoutPath</name>
  <!-- no dataPath -->
</items>
```

## Correct

A data path referring to a form attribute.

```xml
<items xsi:type="form:FormField">
  <name>FieldWithPath</name>
  <dataPath xsi:type="form:DataPath">
    <segments>FormAttribute</segments>
  </dataPath>
</items>
```

## Notes

- Unresolved data paths are reported by the built-in EDT check `form-data-path`, not by this check.
- Command buttons are not checked: they have no data path by design.
- Base forms of extensions are skipped.
