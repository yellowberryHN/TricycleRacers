Function lightdelete%(arg0.light)
    If (arg0\Field8 <> Null) Then
        particledelete(arg0\Field8)
    EndIf
    Delete arg0
    Return $00
End Function
