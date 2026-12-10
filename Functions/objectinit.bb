Function objectinit%()
    Local local0%
    Local local1%
    Local local2%
    objectclear()
    maxobjects = $64
    While (filetype((("Gfx\object" + (Str maxobjects)) + ".png")) <> $01)
        maxobjects = (maxobjects - $01)
    Wend
    Dim objecttexture%(maxobjects)
    Dim objectmesh%(maxobjects)
    Dim objectsurface%(maxobjects)
    Dim objectpreview%(maxobjects)
    Dim obj%(maxobjects)
    For local0 = $00 To maxobjects Step $01
        If (filetype((("Gfx\object" + (Str local0)) + ".3ds")) = $01) Then
            objecttexture(local0) = loadtexture((("Gfx\object" + (Str local0)) + ".png"), $01)
            obj(local0) = loadmesh((("Gfx\object" + (Str local0)) + ".3ds"), $00)
            rotatemesh(obj(local0), -90.0, 0.0, 0.0)
            hideentity(obj(local0))
            entitytexture(obj(local0), objecttexture(local0), $00, $00)
        Else
            obj(local0) = $00
        EndIf
    Next
    objshadowtexture = loadtexture("Gfx\objectshadow.png", $03)
    objshadow = createmesh($00)
    entityblend(objshadow, $02)
    entityalpha(objshadow, 1.0)
    objshadowsurface = createsurface(objshadow, $00)
    entitytexture(objshadow, objshadowtexture, $00, $00)
    objselectcube = createcube($00)
    positionmesh(objselectcube, 0.0, 1.0, 0.0)
    scaleentity(objselectcube, 7.5, 7.5, 7.5, $00)
    entityalpha(objselectcube, 0.2)
    entitycolor(objselectcube, 255.0, 0.0, 0.0)
    hideentity(objselectcube)
    treeinit()
    For local0 = $00 To maxobjects Step $01
        objectpreview(local0) = objectcreatepreview(local0)
    Next
    For local1 = $100 To $300 Step $100
        For local2 = $100 To $300 Step $100
            treecluster($00, (Float local1), 0.0, (Float local2))
            treecluster($01, (Float local1), 0.0, (Float local2))
            treecluster($02, (Float local1), 0.0, (Float local2))
            treecluster($03, (Float local1), 0.0, (Float local2))
            treecluster($04, (Float local1), 0.0, (Float local2))
        Next
    Next
    Return $00
End Function
