Function playerreset%()
    Local local0.player
    For local0 = Each player
        local0\Field20 = 0.0
        local0\Field21 = 0.0
        local0\Field22 = 0.0
        local0\Field23 = 0.0
        local0\Field24 = 0.0
        local0\Field25 = 0.0
        local0\Field29 = $00
        local0\Field30 = $00
        local0\Field35 = $01
        local0\Field36 = $00
        local0\Field37 = $00
        local0\Field38 = $00
        local0\Field39 = $00
        local0\Field42 = $00
        local0\Field43 = $00
        local0\Field45 = $00
        If (mapentity <> $00) Then
            local0\Field31 = loadsprite("Gfx\MapPos.png", $03, mapentity)
            scalesprite(local0\Field31, 0.025, 0.025)
            entitycolor(local0\Field31, (Float local0\Field26), (Float local0\Field27), (Float local0\Field28))
            entityalpha(local0\Field31, 1.0)
            entityfx(local0\Field31, $09)
            positionentity(local0\Field31, entityx(local0\Field4, $01), 0.1, entityz(local0\Field4, $01), $00)
        EndIf
    Next
    Return $00
End Function
