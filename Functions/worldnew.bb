Function worldnew%(arg0%, arg1%, arg2%)
    Local local0%
    Local local1%
    Local local2#
    Local local3%
    Local local4%
    Local local5%
    Local local6%
    Local local7%
    worlddelete()
    arg1 = arg0
    worldskytype = arg0
    worldsky = worldskybox(("Gfx\sky" + (Str worldskytype)))
    entityorder(worldsky, $02)
    worldwaterplane = createmesh($00)
    local0 = createsurface(worldwaterplane, $00)
    local1 = addvertex(local0, 1.0, 0.0, 1.0, 0.0, 16.0, 1.0)
    addvertex(local0, 1023.0, 0.0, 1.0, 16.0, 16.0, 1.0)
    addvertex(local0, 1023.0, 0.0, 1023.0, 16.0, 0.0, 1.0)
    addvertex(local0, 1.0, 0.0, 1023.0, 0.0, 0.0, 1.0)
    addtriangle(local0, (local1 + $02), (local1 + $01), local1)
    addtriangle(local0, (local1 + $03), (local1 + $02), local1)
    entitycolor(worldwaterplane, 255.0, 255.0, 255.0)
    positionentity(worldwaterplane, 0.0, -8.0, 0.0, $00)
    entityalpha(worldwaterplane, 1.0)
    worldwaterplanetexture = loadtexture("Gfx\water2.png", $03)
    entitytexture(worldwaterplane, worldwaterplanetexture, $00, $00)
    local2 = 5120.0
    worldgroundplane = createmesh($00)
    local0 = createsurface(worldgroundplane, $00)
    local1 = addvertex(local0, 0.0, 0.0, 0.0, (0.444 * local2), (0.555 * local2), 1.0)
    addvertex(local0, 1024.0, 0.0, 0.0, (0.555 * local2), (0.555 * local2), 1.0)
    addvertex(local0, 1024.0, 0.0, 1024.0, (0.555 * local2), (0.444 * local2), 1.0)
    addvertex(local0, 0.0, 0.0, 1024.0, (0.444 * local2), (0.444 * local2), 1.0)
    addvertex(local0, -4096.0, 0.0, -4096.0, 0.0, (1.0 * local2), 1.0)
    addvertex(local0, 5120.0, 0.0, -4096.0, (1.0 * local2), (1.0 * local2), 1.0)
    addvertex(local0, 5120.0, 0.0, 5120.0, (1.0 * local2), 0.0, 1.0)
    addvertex(local0, -4096.0, 0.0, 5120.0, 0.0, 0.0, 1.0)
    addtriangle(local0, local1, (local1 + $05), (local1 + $04))
    addtriangle(local0, local1, (local1 + $01), (local1 + $05))
    addtriangle(local0, (local1 + $01), (local1 + $06), (local1 + $05))
    addtriangle(local0, (local1 + $01), (local1 + $02), (local1 + $06))
    addtriangle(local0, (local1 + $07), (local1 + $06), (local1 + $02))
    addtriangle(local0, (local1 + $07), (local1 + $02), (local1 + $03))
    addtriangle(local0, (local1 + $07), (local1 + $03), (local1 + $04))
    addtriangle(local0, (local1 + $03), local1, (local1 + $04))
    updatenormals(worldgroundplane)
    entitypickmode(worldgroundplane, $02, $01)
    If (local3 <> $00) Then
        entitytexture(worldgroundplane, local3, $00, $00)
    EndIf
    positionentity(worldgroundplane, 0.0, -0.38, 0.0, $00)
    worldlight = createlight($01, $00)
    positionentity(worldlight, 512.0, 128.0, 512.0, $00)
    Restore DATA_00000000
    For local4 = $00 To $07 Step $01
        For local5 = $00 To $02 Step $01
            Read worldambientcolor(local4, local5)
        Next
        For local5 = $00 To $02 Step $01
            Read worldlightcolor(local4, local5)
        Next
        Read worldcyclelightalpha(local4)
    Next
    ambientlight((Float worldambientcolor(worldskytype, $00)), (Float worldambientcolor(worldskytype, $01)), (Float worldambientcolor(worldskytype, $02)))
    rotateentity(worldlight, 67.0, -60.0, 0.0, $00)
    lightcolor(worldlight, (Float worldlightcolor(worldskytype, $00)), (Float worldlightcolor(worldskytype, $01)), (Float worldlightcolor(worldskytype, $02)))
    worldterrain = createterrain($100, $00)
    scaleentity(worldterrain, 4.0, 128.0, 4.0, $00)
    positionentity(worldterrain, 0.0, -32.0, 0.0, $00)
    entitypickmode(worldterrain, $02, $01)
    terraindetail(worldterrain, $400, $01)
    terrainshading(worldterrain, $01)
    entitytype(worldterrain, $00, $00)
    worldgroundtexture = loadtexture((("Gfx\tex" + (Str arg1)) + ".jpg"), $09)
    scaletexture(worldgroundtexture, 16.0, 16.0)
    entitytexture(worldterrain, worldgroundtexture, $00, $00)
    If (worldgroundplane <> $00) Then
        entitytexture(worldgroundplane, worldgroundtexture, $00, $00)
    EndIf
    If (arg2 = $00) Then
        For local6 = $00 To $FF Step $01
            For local7 = $00 To $FF Step $01
                worldheight(local6, local7) = 0.25
                modifyterrain(worldterrain, local6, local7, worldheight(local6, local7), $00)
            Next
        Next
    Else
        For local6 = $00 To $FF Step $01
            For local7 = $00 To $FF Step $01
                modifyterrain(worldterrain, local6, local7, worldheight(local6, local7), $00)
            Next
        Next
    EndIf
    Return $00
End Function
