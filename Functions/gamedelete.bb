Function gamedelete%()
    Local local0%
    loadingscreen()
    worlddelete()
    powerupdeleteall()
    powerupclear()
    objectdeleteall()
    objectclear()
    trackclear()
    trackdelete()
    playerclear()
    playerdeleteall()
    weapondeleteall()
    weaponclear()
    lightclear()
    lightdeleteall()
    emittersystemclear()
    mapdelete()
    For local0 = $00 To $03 Step $01
        If (gamesound(local0) <> $00) Then
            freesound(gamesound(local0))
            gamesound(local0) = $00
        EndIf
    Next
    If (gameworldchampionshipimage <> $00) Then
        freetexture(gameworldchampionshipimage)
        gameworldchampionshipimage = $00
    EndIf
    If (gamecamera <> $00) Then
        freeentity(gamecamera)
        gamecamera = $00
    EndIf
    If (gamecamerapivot <> $00) Then
        freeentity(gamecamerapivot)
        gamecamerapivot = $00
    EndIf
    If (gamecamera2 <> $00) Then
        freeentity(gamecamera2)
        gamecamera2 = $00
    EndIf
    If (gamecamerapivot2 <> $00) Then
        freeentity(gamecamerapivot2)
        gamecamerapivot2 = $00
    EndIf
    Return $00
End Function
