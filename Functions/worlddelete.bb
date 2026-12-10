Function worlddelete%()
    If (worldsky <> $00) Then
        freeentity(worldsky)
        worldsky = $00
    EndIf
    If (worldwaterplane <> $00) Then
        freeentity(worldwaterplane)
        worldwaterplane = $00
    EndIf
    If (worldwaterplanetexture <> $00) Then
        freetexture(worldwaterplanetexture)
        worldwaterplanetexture = $00
    EndIf
    If (worldgroundplane <> $00) Then
        freeentity(worldgroundplane)
        worldgroundplane = $00
    EndIf
    If (worldlight <> $00) Then
        freeentity(worldlight)
        worldlight = $00
    EndIf
    If (worldterrain <> $00) Then
        freeentity(worldterrain)
        worldterrain = $00
    EndIf
    If (worldgroundtexture <> $00) Then
        freetexture(worldgroundtexture)
        worldgroundtexture = $00
    EndIf
    Return $00
End Function
