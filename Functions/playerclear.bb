Function playerclear%()
    Local local0%
    For local0 = $00 To $09 Step $01
        If (playerheadtexture(local0) <> $00) Then
            freetexture(playerheadtexture(local0))
            playerheadtexture(local0) = $00
        EndIf
        If (playerbodytexture(local0) <> $00) Then
            freetexture(playerbodytexture(local0))
            playerbodytexture(local0) = $00
        EndIf
    Next
    If (playerentity <> $00) Then
        freeentity(playerentity)
        playerentity = $00
    EndIf
    If (playerwheeltexture <> $00) Then
        freetexture(playerwheeltexture)
        playerwheeltexture = $00
    EndIf
    If (playerpivot <> $00) Then
        freeentity(playerpivot)
        playerpivot = $00
    EndIf
    If (playerlighttexture <> $00) Then
        freetexture(playerlighttexture)
        playerlighttexture = $00
    EndIf
    If (playerdirtemitter <> Null) Then
        emittertypedelete(playerdirtemitter)
        playerdirtemitter = Null
    EndIf
    Return $00
End Function
