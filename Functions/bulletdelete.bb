Function bulletdelete%(arg0.bullet)
    If (arg0\Field2 <> Null) Then
        emitterdelete(arg0\Field2)
    EndIf
    freeentity(arg0\Field1)
    Delete arg0
    Return $00
End Function
