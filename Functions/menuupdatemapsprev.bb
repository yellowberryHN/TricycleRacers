Function menuupdatemapsprev%()
    menucustomaddednum = (menucustomaddednum - $01)
    If (menucustomaddednum < $00) Then
        menucustomaddednum = $00
    EndIf
    menuupdatemaps()
    Return $00
End Function
