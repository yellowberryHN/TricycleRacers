Function objectaddto%(arg0.obj, arg1%)
    If (arg0\Field0 <= $04) Then
        arg0\Field7 = treenew(arg0\Field0, arg0\Field1, arg0\Field2, arg0\Field3, arg1)
    EndIf
    Return $00
End Function
