Function playerinit%()
    Local local0%
    Local local1#
    Local local2%
    Local local3#
    Local local4%
    Local local5%
    Local local6%
    Local local7%
    Local local8%
    playerclear()
    For local0 = $00 To $09 Step $01
        playerheadtexture(local0) = loadtexture((("Models\head" + (Str local0)) + ".png"), $09)
        playerbodytexture(local0) = loadtexture((("Models\body" + (Str local0)) + ".png"), $09)
    Next
    playerwheeltexture = loadtexture("Models\Wheel.png", $03)
    playertriketexture($00) = loadtexture((("Gfx\CyclePaint" + (Str worldskytype)) + ".bmp"), $41)
    playerentity = createpivot($00)
    local1 = -0.1
    local2 = loadanimmesh("Models\NewCharacter.b3d", playerentity)
    rotateentity(local2, 0.0, 180.0, 0.0, $00)
    positionentity(local2, 0.0, local1, 0.0, $00)
    local3 = 0.5
    local4 = loadmesh("Models\wheel.b3d", $00)
    scaleentity(local4, (0.85 * local3), (0.85 * local3), (0.85 * local3), $00)
    rotatemesh(local4, 0.0, 90.0, 0.0)
    positionentity(local4, (0.0 * local3), ((0.9 * local3) + local1), (2.0 * local3), $00)
    entityparent(local4, playerentity, $01)
    entitytexture(local4, playerwheeltexture, $00, $00)
    local4 = loadmesh("Models\wheel.b3d", $00)
    scalemesh(local4, (0.6 * local3), (0.6 * local3), (0.6 * local3))
    rotatemesh(local4, 0.0, 90.0, 0.0)
    positionentity(local4, (1.45 * local3), ((0.6 * local3) + local1), (-1.33 * local3), $00)
    entityparent(local4, playerentity, $01)
    entitytexture(local4, playerwheeltexture, $00, $00)
    local4 = loadmesh("Models\wheel.b3d", $00)
    scalemesh(local4, (0.6 * local3), (0.6 * local3), (0.6 * local3))
    rotatemesh(local4, 0.0, 90.0, 0.0)
    positionentity(local4, (-1.45 * local3), ((0.6 * local3) + local1), (-1.33 * local3), $00)
    entityparent(local4, playerentity, $01)
    entitytexture(local4, playerwheeltexture, $00, $00)
    local5 = loadmesh("Models\pedals.3ds", $00)
    scalemesh(local5, (1.6 * local3), (1.6 * local3), (1.6 * local3))
    rotatemesh(local5, 50.0, 0.0, 0.0)
    entitycolor(local5, 0.0, 0.0, 0.0)
    positionentity(local5, (0.0 * local3), ((0.9 * local3) + local1), (2.0 * local3), $00)
    scaleentity(local2, local3, local3, local3, $00)
    local6 = createsphere($08, $00)
    scaleentity(local6, (1.4 * local3), (1.5 * local3), (1.4 * local3), $00)
    rotateentity(local6, 0.0, 180.0, 0.0, $00)
    positionentity(local6, 0.0, ((5.0 * local3) + local1), 0.0, $00)
    entityparent(local6, playerentity, $01)
    local7 = loadsprite("Gfx\PlayerShadow.png", $33, $00)
    scalesprite(local7, 1.7, 1.7)
    spriteviewmode(local7, $02)
    positionentity(local7, 0.0, (0.1 + local1), 0.0, $00)
    rotateentity(local7, 90.0, 0.0, 0.0, $00)
    entityalpha(local7, 0.75)
    entityparent(local7, playerentity, $01)
    local8 = createsprite($00)
    scalesprite(local8, (5.0 * local3), (5.0 * local3))
    spriteviewmode(local8, $02)
    positionentity(local8, 0.0, (0.2 * local3), (7.0 * local3), $00)
    rotateentity(local8, 90.0, 0.0, 0.0, $00)
    playerlighttexture = loadtexture("Gfx\BikeLight.png", $01)
    entitytexture(local8, playerlighttexture, $00, $00)
    entityblend(local8, $03)
    entityparent(local8, playerentity, $01)
    hideentity(playerentity)
    playerpivot = createpivot($00)
    playerdirtemitter = emittertypenew($00, $01, 200.0, 300.0, $27, $1F, $17, $FFFFFFFE, $FFFFFFFF, $FFFFFFFF, 0.75, -0.025, 3.0, 3.0, 0.5, 0.0, 0.3, -0.01, 0.01, 0.0, 0.01, 0.02, 0.0)
    Restore DATA_000001C0
    For local0 = $00 To $09 Step $01
        Read playercharacterr(local0)
        Read playercharacterg(local0)
        Read playercharacterb(local0)
    Next
    Return $00
End Function
