Function playernew.player(arg0$, arg1%, arg2%, arg3%, arg4%, arg5%)
    Local local0.player
    Local local1%
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    local0 = (New player)
    If (arg0 <> "") Then
        local0\Field0 = arg0
    Else
        local0\Field0 = playerrandomname("Gfx\Fnames")
    EndIf
    local0\Field1 = arg1
    local0\Field2 = arg5
    local0\Field26 = playercharacterr(local0\Field1)
    local0\Field27 = playercharacterg(local0\Field1)
    local0\Field28 = playercharacterb(local0\Field1)
    local0\Field4 = copyentity(playerentity, $00)
    local0\Field5 = createpivot($00)
    entitytype(local0\Field4, $02, $00)
    entityradius(local0\Field4, 0.2, 0.0)
    local0\Field6 = getchild(local0\Field4, $01)
    entitytexture(local0\Field6, playerbodytexture(local0\Field1), $00, $00)
    For local1 = $00 To $02 Step $01
        local0\Field8[local1] = getchild(local0\Field4, (local1 + $02))
    Next
    local0\Field9 = getchild(local0\Field4, $04)
    local0\Field10 = getchild(local0\Field4, $05)
    local0\Field11 = getchild(local0\Field4, $06)
    local0\Field12 = getchild(local0\Field4, $07)
    entityalpha(local0\Field12, worldcyclelightalpha(worldskytype))
    entityparent(local0\Field11, $00, $01)
    entitytexture(local0\Field10, playerheadtexture(local0\Field1), $00, $00)
    local0\Field7 = loadmesh((("Models\trike" + (Str local0\Field1)) + ".3ds"), $00)
    entitycolor(local0\Field7, (Float local0\Field26), (Float local0\Field27), (Float local0\Field28))
    local2 = 0.5
    rotatemesh(local0\Field7, 90.0, 0.0, 0.0)
    rotatemesh(local0\Field7, 0.0, 0.0, 180.0)
    scalemesh(local0\Field7, (1.6 * local2), (1.6 * local2), (1.6 * local2))
    entityparent(local0\Field7, local0\Field4, $01)
    local0\Field14 = local3
    local0\Field15 = local4
    local0\Field16 = local5
    positionentity(local0\Field4, local0\Field14, local0\Field15, local0\Field16, $00)
    If (mapentity <> $00) Then
        local0\Field31 = loadsprite("Gfx\MapPos.png", $03, mapentity)
        scalesprite(local0\Field31, 0.025, 0.025)
        entitycolor(local0\Field31, (Float arg2), (Float arg3), (Float arg4))
        entityalpha(local0\Field31, 1.0)
        entityfx(local0\Field31, $09)
    EndIf
    local0\Field41 = emitternew(playerdirtemitter, 0.0, 1.0, -2.0, $00, local0\Field4, 0.0, 0.0, 0.0)
    If (((local0\Field2 > $00) And $00) <> 0) Then
        If (((playercontrol((local0\Field2 - $01)) = $01) And (playercontrol(($01 - (local0\Field2 - $01))) = $00)) <> 0) Then
            For local1 = $00 To $03 Step $01
                If (joytype(local1) > $00) Then
                    local0\Field3 = (local1 + $01)
                EndIf
            Next
        EndIf
    EndIf
    Return local0
    Return Null
End Function
