Function powerupuse%(arg0.player)
    If (arg0\Field29 < $01) Then
        Return $00
    EndIf
    If (arg0\Field2 = $00) Then
        If (arg0\Field30 < $02) Then
            tformvector(0.0, 0.0, 1.0, arg0\Field4, $00)
            If (0.1 > tformedy()) Then
                weaponnew(arg0\Field30, arg0)
                arg0\Field29 = (arg0\Field29 - $01)
            EndIf
        Else
            weaponnew(arg0\Field30, arg0)
            arg0\Field29 = (arg0\Field29 - $01)
        EndIf
    Else
        weaponnew(arg0\Field30, arg0)
        arg0\Field29 = (arg0\Field29 - $01)
    EndIf
    Return $00
End Function
