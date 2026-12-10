Function winnerdelete%()
    If (winnerlight <> $00) Then
        freeentity(winnerlight)
        winnerlight = $00
    EndIf
    If (winnercamera <> $00) Then
        freeentity(winnercamera)
        winnercamera = $00
    EndIf
    If (winnercamerapivot <> $00) Then
        freeentity(winnercamerapivot)
        winnercamerapivot = $00
    EndIf
    If (winnerstand <> $00) Then
        freeentity(winnerstand)
        winnerstand = $00
    EndIf
    If (winnerstandtexture <> $00) Then
        freetexture(winnerstandtexture)
        winnerstandtexture = $00
    EndIf
    If (winnernumber1 <> $00) Then
        freeentity(winnernumber1)
        winnernumber1 = $00
    EndIf
    If (winnernumber2 <> $00) Then
        freeentity(winnernumber2)
        winnernumber2 = $00
    EndIf
    If (winnernumber3 <> $00) Then
        freeentity(winnernumber3)
        winnernumber3 = $00
    EndIf
    If (winnerplane <> $00) Then
        freeentity(winnerplane)
        winnerplane = $00
    EndIf
    If (winnerplanetexture <> $00) Then
        freetexture(winnerplanetexture)
        winnerplanetexture = $00
    EndIf
    If (winnersky <> $00) Then
        freeentity(winnersky)
        winnersky = $00
    EndIf
    If (winnercharacter1 <> $00) Then
        freeentity(winnercharacter1)
        winnercharacter1 = $00
    EndIf
    If (winnercharacter2 <> $00) Then
        freeentity(winnercharacter2)
        winnercharacter2 = $00
    EndIf
    If (winnercharacter3 <> $00) Then
        freeentity(winnercharacter3)
        winnercharacter3 = $00
    EndIf
    If (winnercharactertex1 <> $00) Then
        freetexture(winnercharactertex1)
        winnercharactertex1 = $00
    EndIf
    If (winnercharactertex2 <> $00) Then
        freetexture(winnercharactertex2)
        winnercharactertex2 = $00
    EndIf
    If (winnercharactertex3 <> $00) Then
        freetexture(winnercharactertex3)
        winnercharactertex3 = $00
    EndIf
    If (winnercharacterheadtex1 <> $00) Then
        freetexture(winnercharacterheadtex1)
        winnercharacterheadtex1 = $00
    EndIf
    If (winnercharacterheadtex2 <> $00) Then
        freetexture(winnercharacterheadtex2)
        winnercharacterheadtex2 = $00
    EndIf
    If (winnercharacterheadtex3 <> $00) Then
        freetexture(winnercharacterheadtex3)
        winnercharacterheadtex3 = $00
    EndIf
    Return $00
End Function
