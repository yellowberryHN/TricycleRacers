Function menuupdatemapsnext%()
    Local local0%
    Local local1.gamerace
    local0 = $00
    For local1 = Each gamerace
        local0 = (local0 + $01)
    Next
    If (local0 >= $0A) Then
        menucustomaddednum = (menucustomaddednum + $01)
        If (menucustomaddednum >= (local0 - $0A)) Then
            menucustomaddednum = (local0 - $0A)
        EndIf
    EndIf
    menuupdatemaps()
    Return $00
End Function
