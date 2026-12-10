Function powerupinit%()
    Local local0%
    Local local1%
    Local local2%
    powerupclear()
    local0 = readfile("Language\powernames")
    If (local0 <> $00) Then
        local1 = $00
        While (((eof(local0) = $00) And (local1 < $32)) <> 0)
            powerupname(local1) = readline(local0)
            local1 = (local1 + $01)
        Wend
        closefile(local0)
    EndIf
    powerupmax = $0E
    powerupshadow = createmesh($00)
    local2 = createsurface(powerupshadow, $00)
    addvertex(local2, -1.0, 0.0, 1.0, 0.0, 0.0, 1.0)
    addvertex(local2, 1.0, 0.0, 1.0, 1.0, 0.0, 1.0)
    addvertex(local2, -1.0, 0.0, -1.0, 0.0, 1.0, 1.0)
    addvertex(local2, 1.0, 0.0, -1.0, 1.0, 1.0, 1.0)
    addtriangle(local2, $00, $01, $03)
    addtriangle(local2, $00, $03, $02)
    scalemesh(powerupshadow, 2.0, 1.0, 2.0)
    entityalpha(powerupshadow, 0.75)
    powerupshadowtexture = loadtexture("Gfx\objectshadow.png", $03)
    entitytexture(powerupshadow, powerupshadowtexture, $00, $00)
    hideentity(powerupshadow)
    For local1 = $00 To $14 Step $01
        poweruptemplate(local1) = createsprite(poweruptemplate(local1))
        scalesprite(poweruptemplate(local1), 1.5, 1.5)
        entityalpha(poweruptemplate(local1), 1.0)
        poweruptexturegui(local1) = loadtexture((("Gfx\powerup" + (Str local1)) + ".png"), $0B)
        If (poweruptexturegui(local1) <> $00) Then
            entitytexture(poweruptemplate(local1), poweruptexturegui(local1), $00, $00)
        EndIf
        hideentity(poweruptemplate(local1))
    Next
    powerupemittertype($00) = emittertypenew($32, $02, 750.0, 750.0, $00, $00, $FF, $00, $00, $00, 1.0, -0.05, 6.5, 6.5, 0.0, 0.0, 0.0, -0.1, -0.1, -0.1, 0.1, 0.1, 0.1)
    powerupselectcube = createcube($00)
    positionmesh(powerupselectcube, 0.0, 1.0, 0.0)
    scaleentity(powerupselectcube, 2.5, 2.5, 2.5, $00)
    entityalpha(powerupselectcube, 0.2)
    entitycolor(powerupselectcube, 255.0, 255.0, 255.0)
    hideentity(powerupselectcube)
    Return $00
End Function
