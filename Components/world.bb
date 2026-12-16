Dialect "secure"

Dim worldheight#($FF, $FF)

Global watertextureu#
Global watertexturev#
Global worldgroundplane%
Global worldgroundtexture%
Global worldlight%
Global worldsky%
Global worldskytype%
Global worldterrain%
Global worldwaterplane%
Global worldwaterplanetexture%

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

Function worldfogupdate%(arg0%)
    Local local0#
    Local local1#
    If (0.01 > trackfogintensity) Then
        camerafogmode(arg0, $00)
    Else
        camerafogmode(arg0, $01)
        camerafogcolor(arg0, (Float trackfogcolorr), (Float trackfogcolorg), (Float trackfogcolorb))
        local0 = ((1.0 - trackfogintensity) * 3000.0)
        local1 = ((1.0 - trackfogintensity) * 400.0)
        camerafogrange(arg0, local1, local0)
    EndIf
    Return $00
End Function

Function worldmaketrans%(arg0#)
    entityalpha(worldsky, arg0)
    entityalpha(worldwaterplane, arg0)
    entityalpha(worldgroundplane, arg0)
    entityalpha(worldterrain, arg0)
    If (track <> $00) Then
        entityalpha(track, arg0)
    EndIf
    If (trackcopy <> $00) Then
        entityalpha(trackcopy, arg0)
    EndIf
    If (trackwall <> $00) Then
        entityalpha(trackwall, arg0)
    EndIf
    If (trackwallcopy <> $00) Then
        entityalpha(trackwallcopy, arg0)
    EndIf
    If (tracklights <> $00) Then
        entityalpha(tracklights, arg0)
    EndIf
    Return $00
End Function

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
    Restore world_light_info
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

Function worldskybox%(arg0$)
    Local local0%
    Local local1%
    Local local2%
    local0 = createmesh($00)
    local1 = loadbrush((arg0 + "_0.png"), $231, 1.0, 1.0)
    local2 = createsurface(local0, local1)
    addvertex(local2, -1.0, 1.0, -1.0, 0.0, 0.0, 1.0)
    addvertex(local2, 1.0, 1.0, -1.0, 1.0, 0.0, 1.0)
    addvertex(local2, 1.0, -1.0, -1.0, 1.0, 1.0, 1.0)
    addvertex(local2, -1.0, -1.0, -1.0, 0.0, 1.0, 1.0)
    addtriangle(local2, $00, $01, $02)
    addtriangle(local2, $00, $02, $03)
    freebrush(local1)
    local1 = loadbrush((arg0 + "_1.png"), $231, 1.0, 1.0)
    local2 = createsurface(local0, local1)
    addvertex(local2, 1.0, 1.0, -1.0, 0.0, 0.0, 1.0)
    addvertex(local2, 1.0, 1.0, 1.0, 1.0, 0.0, 1.0)
    addvertex(local2, 1.0, -1.0, 1.0, 1.0, 1.0, 1.0)
    addvertex(local2, 1.0, -1.0, -1.0, 0.0, 1.0, 1.0)
    addtriangle(local2, $00, $01, $02)
    addtriangle(local2, $00, $02, $03)
    freebrush(local1)
    local1 = loadbrush((arg0 + "_2.png"), $231, 1.0, 1.0)
    local2 = createsurface(local0, local1)
    addvertex(local2, 1.0, 1.0, 1.0, 0.0, 0.0, 1.0)
    addvertex(local2, -1.0, 1.0, 1.0, 1.0, 0.0, 1.0)
    addvertex(local2, -1.0, -1.0, 1.0, 1.0, 1.0, 1.0)
    addvertex(local2, 1.0, -1.0, 1.0, 0.0, 1.0, 1.0)
    addtriangle(local2, $00, $01, $02)
    addtriangle(local2, $00, $02, $03)
    freebrush(local1)
    local1 = loadbrush((arg0 + "_3.png"), $231, 1.0, 1.0)
    local2 = createsurface(local0, local1)
    addvertex(local2, -1.0, 1.0, 1.0, 0.0, 0.0, 1.0)
    addvertex(local2, -1.0, 1.0, -1.0, 1.0, 0.0, 1.0)
    addvertex(local2, -1.0, -1.0, -1.0, 1.0, 1.0, 1.0)
    addvertex(local2, -1.0, -1.0, 1.0, 0.0, 1.0, 1.0)
    addtriangle(local2, $00, $01, $02)
    addtriangle(local2, $00, $02, $03)
    freebrush(local1)
    local1 = loadbrush((arg0 + "_4.png"), $231, 1.0, 1.0)
    local2 = createsurface(local0, local1)
    addvertex(local2, -1.0, 1.0, 1.0, 0.0, 1.0, 1.0)
    addvertex(local2, 1.0, 1.0, 1.0, 0.0, 0.0, 1.0)
    addvertex(local2, 1.0, 1.0, -1.0, 1.0, 0.0, 1.0)
    addvertex(local2, -1.0, 1.0, -1.0, 1.0, 1.0, 1.0)
    addtriangle(local2, $00, $01, $02)
    addtriangle(local2, $00, $02, $03)
    freebrush(local1)
    scaleentity(local0, 50.0, 50.0, 50.0, $00)
    flipmesh(local0)
    entityfx(local0, $01)
    Return local0
    Return $00
End Function

Function worldupdate%()
    Local local0#
    local0 = (Float (millisecs() Sar $04))
    positionentity(worldwaterplane, 0.0, ((sin(local0) * 0.5) + -10.0), 0.0, $00)
    watertextureu = (watertextureu + 0.001)
    watertexturev = (watertexturev + 0.002)
    positiontexture(worldwaterplanetexture, watertextureu, watertexturev)
    Return $00
End Function

Function worldupdatesky%(arg0%)
    positionentity(worldsky, entityx(arg0, $01), entityy(arg0, $01), entityz(arg0, $01), $00)
    Return $00
End Function

.world_light_info
; world 0
Data $60, $60, $60 ; ambient color
Data $FF, $FF, $FF ; light color
Data $00 ; "cycle light alpha"

; world 1
Data $60, $60, $60
Data $FF, $FF, $FF
Data $00

; world 2
Data $30, $30, $30
Data $C4, $C4, $C4
Data $00

; world 3
Data $20, $20, $20
Data $4B, $4B, $4B
Data 0.8

; world 4
Data $64, $64, $64
Data $FF, $FF, $FF
Data $00

; world 5
Data $64, $64, $64
Data $70, $70, $70
Data $00

; world 6
Data $32, $32, $32
Data $00, $00, $00
Data $01

; world 7
Data $30, $30, $30
Data $C4, $C4, $C4
Data $00