<p align="center"><a href="Table-of-Contents.md">Table of Contents</a></p>
<p align="center"><a href="RequestToObjectBinder.md">RequestToObjectBinder</a> &lt; Custom PlayRequestExtractor</p>

By default, `PlayRequestExtractor.Default` extracts values from both the query string and the form-encoded body,
concatenating values for matching keys:

```scala
object PlayRequestExtractor {
  object Default extends PlayRequestExtractor {
    override def extractValuesMapUsing(requestHeader: RequestHeader, content: AnyContent): ValuesMap = {
      val queryString = requestHeader.queryString
      val formUrlEncodedBody = content match {
        case AnyContentAsFormUrlEncoded(data)                 => data
        case AnyContentAsMultipartFormData(multipartFormData) => multipartFormData.dataParts
        case _                                                => Map.empty[String, Seq[String]]
      }
      val allKeys = queryString.keySet ++ formUrlEncodedBody.keySet
      ValuesMap(allKeys.map { key =>
        key -> (formUrlEncodedBody.getOrElse(key, Nil) ++ queryString.getOrElse(key, Nil))
      }.toMap)
    }

    override def extractBindingContextFromRequest(request: Request[SourceContent]): BindingContext =
      BindingContext.empty
  }
}
```

To customize extraction, implement `PlayRequestExtractor` and provide it as a given:

```scala
object MyExtractor extends PlayRequestExtractor {
  override def extractValuesMapUsing(requestHeader: RequestHeader, content: AnyContent): ValuesMap =
    // custom extraction logic
    ???

  override def extractBindingContextFromRequest(request: Request[SourceContent]): BindingContext =
    // custom binding context
    ???
}

given PlayRequestExtractor = MyExtractor
```
