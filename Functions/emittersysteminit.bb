Function emittersysteminit%()
    Local local0%
    Local local1%
    emittersystemclear()
    local0 = loadbrush("Gfx\Light1.png", $3B, 1.0, 1.0)
    emittermesh = createmesh($00)
    emittersurface = createsurface(emittermesh, local0)
    entityfx(emittermesh, $03)
    entityblend(emittermesh, $03)
    freebrush(local0)
    Dim particlequad%($180)
    Dim particlequadassigned%($180)
    For local1 = $00 To $180 Step $01
        particlequad(local1) = addvertex(emittersurface, 0.0, 0.0, 0.0, 0.5, -0.4, 1.0)
        addvertex(emittersurface, 0.0, 0.0, 0.0, 1.4, 1.0, 1.0)
        addvertex(emittersurface, 0.0, 0.0, 0.0, -0.4, 1.0, 1.0)
        addtriangle(emittersurface, particlequad(local1), (particlequad(local1) + $01), (particlequad(local1) + $02))
        vertexcolor(emittersurface, particlequad(local1), 0.0, 0.0, 0.0, 0.0)
        vertexcolor(emittersurface, (particlequad(local1) + $01), 0.0, 0.0, 0.0, 0.0)
        vertexcolor(emittersurface, (particlequad(local1) + $02), 0.0, 0.0, 0.0, 0.0)
        vertexcoords(emittersurface, particlequad(local1), 0.0, -500000.0, 0.0)
        vertexcoords(emittersurface, (particlequad(local1) + $01), 0.0, -500000.0, 0.0)
        vertexcoords(emittersurface, (particlequad(local1) + $02), 0.0, -500000.0, 0.0)
    Next
    Return $00
End Function
