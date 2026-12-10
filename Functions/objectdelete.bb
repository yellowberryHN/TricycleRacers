Function objectdelete%(arg0.obj, arg1%)
    If (arg0\Field7 <> Null) Then
        treedelete(arg0\Field7, arg1)
    EndIf
    Delete arg0
    If (arg1 = $01) Then
        objectupdate()
    EndIf
    Return $00
End Function
