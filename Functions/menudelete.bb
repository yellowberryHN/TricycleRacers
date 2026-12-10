Function menudelete%()
    loadingscreen()
    mapdelete()
    alphaclear()
    If (menulisten <> $00) Then
        freeentity(menulisten)
        menulisten = $00
    EndIf
    If (menucharacterpivot <> $00) Then
        freeentity(menucharacterpivot)
        menucharacterpivot = $00
    EndIf
    If (menucamera <> $00) Then
        freeentity(menucamera)
        menucamera = $00
    EndIf
    If (menucamerapivot <> $00) Then
        freeentity(menucamerapivot)
        menucamerapivot = $00
    EndIf
    objectclear()
    powerupclear()
    weaponclear()
    trackclear()
    worlddelete()
    playerclear()
    playerdeleteall()
    emittersystemclear()
    menuscenedelete()
    Return $00
End Function
