Function menuupdate%()
    Local local0#
    Local local1#
    Local local2#
    Local local3#
    Local local4#
    Local local5%
    Local local6#
    Local local7#
    Local local8#
    Local local9#
    rotateentity(menucharacter, 0.0, ((sin((Float (millisecs() / $0A))) * 50.0) + 180.0), 0.0, $00)
    rotateentity(menucharacter2, 0.0, ((cos((Float (millisecs() / $0A))) * 50.0) + 180.0), 0.0, $00)
    local0 = (Float (millisecs() / $1E))
    local1 = ((sin((Float (millisecs() / $0A))) * 10.0) + 20.0)
    local2 = (entityx(followplayer\Field4, $00) + (sin(local0) * local1))
    local3 = (entityy(followplayer\Field4, $00) + 5.0)
    local4 = (entityz(followplayer\Field4, $00) + (cos(local0) * local1))
    local5 = linepick(local2, 500.0, local4, 0.0, -510.0, 0.0, 0.0)
    local6 = (pickedy() + 8.0)
    If (local3 > local6) Then
        local6 = local3
    EndIf
    local7 = ((local2 - entityx(menucamera, $00)) * 0.2)
    local8 = ((local6 - entityy(menucamera, $00)) * 0.2)
    local9 = ((local4 - entityz(menucamera, $00)) * 0.2)
    translateentity(menucamera, local7, local8, local9, $00)
    tformpoint(0.0, 4.0, 0.0, followplayer\Field4, $00)
    local7 = ((tformedx() - entityx(menucamerapivot, $00)) * 0.9)
    local8 = ((tformedy() - entityy(menucamerapivot, $00)) * 0.9)
    local9 = ((tformedz() - entityz(menucamerapivot, $00)) * 0.9)
    translateentity(menucamerapivot, local7, local8, local9, $00)
    pointentity(menucamera, menucamerapivot, 0.0)
    playerupdate()
    worldupdate()
    worldupdatesky(menucamera)
    powerupupdate()
    weaponupdate()
    emitterupdate()
    emitterrender(menucamera)
    Return $00
End Function
