Function alphaclear%()
    alphaguidelete($00)
    alphapointerdelete()
    If (alphacamerapivot <> $00) Then
        freeentity(alphacamerapivot)
        alphacamerapivot = $00
    EndIf
    If (alphacamera <> $00) Then
        freeentity(alphacamera)
        alphacamera = $00
    EndIf
    Return $00
End Function
