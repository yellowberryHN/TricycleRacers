Function powerupdelete%(arg0.powerup)
    freeentity(arg0\Field3)
    If (arg0\Field8 <> $00) Then
        freeentity(arg0\Field8)
    EndIf
    Delete arg0
    Return $00
End Function
