Dialect "secure"

Global winnercamera%
Global winnercamerapivot%
Global winnercharacter1%
Global winnercharacter2%
Global winnercharacter3%
Global winnercharacterheadtex1%
Global winnercharacterheadtex2%
Global winnercharacterheadtex3%
Global winnercharactertex1%
Global winnercharactertex2%
Global winnercharactertex3%
Global winnerlight%
Global winnernumber1%
Global winnernumber2%
Global winnernumber3%
Global winnerplane%
Global winnerplanetexture%
Global winnersky%
Global winnerstand%
Global winnerstandtexture%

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

Function winnernew%(arg0$, arg1%, arg2%, arg3%)
    Local local0%
    Local local1%
    Local local2%
    Local local3%
    Local local4%
    Local local5%
    winnerlight = createlight($01, $00)
    rotateentity(winnerlight, 40.0, 60.0, 0.0, $00)
    winnercamerapivot = createpivot($00)
    positionentity(winnercamerapivot, 0.0, 3.0, 0.0, $00)
    winnercamera = createcamera(winnercamerapivot)
    winnerstand = loadmesh("Models\stand.3ds", $00)
    rotatemesh(winnerstand, -90.0, 0.0, 0.0)
    winnerstandtexture = loadtexture("Gfx\stand.png", $01)
    entitytexture(winnerstand, winnerstandtexture, $00, $00)
    winnernumber1 = loadsprite("Gfx\stand1.png", $03, $00)
    winnernumber2 = loadsprite("Gfx\stand2.png", $03, $00)
    winnernumber3 = loadsprite("Gfx\stand3.png", $03, $00)
    scalesprite(winnernumber1, 0.75, 0.75)
    scalesprite(winnernumber2, 0.75, 0.75)
    scalesprite(winnernumber3, 0.5, 0.5)
    spriteviewmode(winnernumber1, $02)
    spriteviewmode(winnernumber2, $02)
    spriteviewmode(winnernumber3, $02)
    positionentity(winnernumber1, 0.0, 1.2, -1.1, $00)
    positionentity(winnernumber2, -2.0, 0.65, -1.1, $00)
    positionentity(winnernumber3, 2.0, 0.38, -1.1, $00)
    winnerplane = createplane($01, $00)
    winnerplanetexture = loadtexture("Gfx\winnerground.png", $09)
    entitytexture(winnerplane, winnerplanetexture, $00, $00)
    scaletexture(winnerplanetexture, 64.0, 64.0)
    winnersky = worldskybox("Gfx\sky0")
    entityorder(winnersky, $02)
    winnercharacter1 = loadanimmesh("Models\Winner.b3d", $00)
    local0 = loadanimmesh("Models\Trophy.b3d", winnercharacter1)
    moveentity(local0, 0.0, 0.0, -0.3)
    entitycolor(local0, 255.0, 218.0, 0.0)
    scaleentity(winnercharacter1, 0.6, 0.6, 0.6, $00)
    positionentity(winnercharacter1, 0.0, 2.0, 0.0, $00)
    local1 = createsphere($18, winnercharacter1)
    scaleentity(local1, 1.4, 1.5, 1.3, $00)
    positionentity(local1, 0.0, 5.3, 0.0, $00)
    winnercharactertex1 = loadtexture((("Models\body" + (Str arg1)) + ".png"), $01)
    winnercharacterheadtex1 = loadtexture((("Models\head" + (Str arg1)) + ".png"), $01)
    entitytexture(winnercharacter1, winnercharactertex1, $00, $00)
    entitytexture(local1, winnercharacterheadtex1, $00, $00)
    winnercharacter2 = loadanimmesh("Models\Winner.b3d", $00)
    local0 = loadanimmesh("Models\Trophy.b3d", winnercharacter2)
    moveentity(local0, 0.0, 0.0, -0.3)
    entitycolor(local0, 190.0, 190.0, 190.0)
    scaleentity(winnercharacter2, 0.6, 0.6, 0.6, $00)
    positionentity(winnercharacter2, -2.0, 1.3333, 0.0, $00)
    local2 = createsphere($18, winnercharacter2)
    scaleentity(local2, 1.4, 1.5, 1.3, $00)
    positionentity(local2, 0.0, 5.3, 0.0, $00)
    winnercharactertex2 = loadtexture((("Models\body" + (Str arg2)) + ".png"), $01)
    winnercharacterheadtex2 = loadtexture((("Models\head" + (Str arg2)) + ".png"), $01)
    entitytexture(winnercharacter2, winnercharactertex2, $00, $00)
    entitytexture(local2, winnercharacterheadtex2, $00, $00)
    winnercharacter3 = loadanimmesh("Models\Winner.b3d", $00)
    local0 = loadanimmesh("Models\Trophy.b3d", winnercharacter3)
    moveentity(local0, 0.0, 0.0, -0.3)
    entitycolor(local0, 255.0, 90.0, 32.0)
    scaleentity(winnercharacter3, 0.6, 0.6, 0.6, $00)
    positionentity(winnercharacter3, 2.0, 0.6667, 0.0, $00)
    local3 = createsphere($18, winnercharacter3)
    scaleentity(local3, 1.4, 1.5, 1.3, $00)
    positionentity(local3, 0.0, 5.3, 0.0, $00)
    winnercharactertex3 = loadtexture((("Models\body" + (Str arg3)) + ".png"), $01)
    winnercharacterheadtex3 = loadtexture((("Models\head" + (Str arg3)) + ".png"), $01)
    entitytexture(winnercharacter3, winnercharactertex3, $00, $00)
    entitytexture(local3, winnercharacterheadtex3, $00, $00)
    alphatofront()
    alphasettext("winner", arg0, $FFFFFFFF)
    alphamenuset("Winner")
    alphasettext("winnertext", languagefindtext("winnertext"), $FFFFFFFF)
    fadenew($00, $00, $00, $00)
    Repeat
        alphagui()
        positionentity(winnercamera, 0.0, ((sin((Float (millisecs() / $23))) * 2.0) + 2.0), ((cos((Float (millisecs() / $1E))) * 4.0) + -10.0), $00)
        rotateentity(winnercamerapivot, 0.0, (sin((Float (millisecs() / $1E))) * 50.0), 0.0, $00)
        pointentity(winnercamera, winnercamerapivot, 0.0)
        local4 = getchild(winnercharacter1, $02)
        aligntovector(local1, (entityx(local1, $01) - entityx(winnercamera, $01)), (entityy(local1, $01) - entityy(winnercamera, $01)), (entityz(local1, $01) - entityz(winnercamera, $01)), $03, 0.05)
        rotateentity(local1, entitypitch(local1, $01), entityyaw(local1, $01), 0.0, $00)
        rotateentity(local2, -20.0, (sin((Float (millisecs() / $0A))) * 30.0), 0.0, $00)
        rotateentity(local3, -20.0, (sin((Float ((millisecs() / $0A) + $5A))) * 30.0), 0.0, $00)
        positionentity(winnersky, entityx(winnercamera, $01), entityy(winnercamera, $01), entityz(winnercamera, $01), $00)
        renderworld(1.0)
        fadeupdate()
        vwait($01)
        flip($00)
        If (menunumberplayers = $00) Then
            local5 = (keyhit(playerkey($00, $04)) Or joyhit($01, $00))
        Else
            local5 = (((keyhit(playerkey($00, $04)) Or keyhit(playerkey($01, $04))) Or joyhit($01, $00)) Or joyhit($01, $01))
        EndIf
        If ((keydown($01) Or (local5 = $01)) <> 0) Then
            fadenew($01, $00, $00, $00)
        EndIf
    Until (fadecomplete = $02)
    winnerdelete()
    Return $00
End Function
