Function weapondelete%(arg0.weapon)
    freeentity(arg0\Field7)
    If (arg0\Field9 <> Null) Then
        emitterdelete(arg0\Field9)
    EndIf
    If (arg0\Field10 <> Null) Then
        emitterdelete(arg0\Field10)
    EndIf
    If (((arg0\Field0 = $0A) Or (arg0\Field0 = $0D)) <> 0) Then
        If (arg0\Field13 <> $00) Then
            freeentity(arg0\Field13)
        EndIf
    EndIf
    If (arg0\Field0 = $0A) Then
        If (arg0\Field15 <> $00) Then
            freeentity(arg0\Field15)
        EndIf
    EndIf
    If (arg0\Field11 <> Null) Then
        arg0\Field11\Field47 = Null
    EndIf
    Delete arg0
    Return $00
End Function
