Function gameupdate%()
    Local local0%
    Local local1#
    Local local2#
    Local local3#
    Local local4#
    Local local5%
    Local local6#
    Local local7#
    Local local8#
    Local local9#
    Local local10%
    If ((((player1\Field2 > $00) And (gameevent <> $FFFFFFF6)) And (gameevent <> $FFFFFFF5)) <> 0) Then
        tformpoint(0.0, 5.0, -7.0, player1\Field4, $00)
        local0 = linepick(tformedx(), 500.0, tformedz(), 0.0, -510.0, 0.0, 0.0)
        local1 = (pickedy() + 5.0)
        If (tformedy() > local1) Then
            local1 = tformedy()
        EndIf
        local2 = ((tformedx() - entityx(gamecamera, $00)) * 0.2)
        local3 = ((local1 - entityy(gamecamera, $00)) * 0.2)
        local4 = ((tformedz() - entityz(gamecamera, $00)) * 0.2)
        translateentity(gamecamera, local2, local3, local4, $00)
        tformpoint(0.0, 5.0, -4.0, player1\Field4, $00)
        local2 = ((tformedx() - entityx(gamecamerapivot, $00)) * 0.3)
        local3 = ((tformedy() - entityy(gamecamerapivot, $00)) * 0.3)
        local4 = ((tformedz() - entityz(gamecamerapivot, $00)) * 0.3)
        translateentity(gamecamerapivot, local2, local3, local4, $00)
        editorpoint(gamecamera, entityx(gamecamerapivot, $00), entityy(gamecamerapivot, $00), entityz(gamecamerapivot, $00))
    Else
        local5 = (millisecs() / $14)
        local6 = ((sin((Float (millisecs() / $0A))) * 10.0) + 20.0)
        local7 = (entityx(player1\Field4, $00) + (sin((Float local5)) * local6))
        local8 = (entityy(player1\Field4, $00) + 5.0)
        local9 = (entityz(player1\Field4, $00) + (cos((Float local5)) * local6))
        local0 = linepick(local7, 500.0, local9, 0.0, -510.0, 0.0, 0.0)
        local1 = (pickedy() + 8.0)
        If (local8 > local1) Then
            local1 = local8
        EndIf
        local2 = ((local7 - entityx(gamecamera, $00)) * 0.2)
        local3 = ((local1 - entityy(gamecamera, $00)) * 0.2)
        local4 = ((local9 - entityz(gamecamera, $00)) * 0.2)
        translateentity(gamecamera, local2, local3, local4, $00)
        tformpoint(0.0, 4.0, 0.0, player1\Field4, $00)
        local2 = ((tformedx() - entityx(gamecamerapivot, $00)) * 0.9)
        local3 = ((tformedy() - entityy(gamecamerapivot, $00)) * 0.9)
        local4 = ((tformedz() - entityz(gamecamerapivot, $00)) * 0.9)
        translateentity(gamecamerapivot, local2, local3, local4, $00)
        pointentity(gamecamera, gamecamerapivot, 0.0)
    EndIf
    If (menunumberplayers = $01) Then
        If ((((player2\Field2 > $00) And (gameevent <> $FFFFFFF6)) And (gameevent <> $FFFFFFF5)) <> 0) Then
            tformpoint(0.0, 5.0, -7.0, player2\Field4, $00)
            local0 = linepick(tformedx(), 500.0, tformedz(), 0.0, -510.0, 0.0, 0.0)
            local1 = (pickedy() + 5.0)
            If (tformedy() > local1) Then
                local1 = tformedy()
            EndIf
            local2 = ((tformedx() - entityx(gamecamera2, $00)) * 0.2)
            local3 = ((local1 - entityy(gamecamera2, $00)) * 0.2)
            local4 = ((tformedz() - entityz(gamecamera2, $00)) * 0.2)
            translateentity(gamecamera2, local2, local3, local4, $00)
            tformpoint(0.0, 5.0, -4.0, player2\Field4, $00)
            local2 = ((tformedx() - entityx(gamecamerapivot2, $00)) * 0.3)
            local3 = ((tformedy() - entityy(gamecamerapivot2, $00)) * 0.3)
            local4 = ((tformedz() - entityz(gamecamerapivot2, $00)) * 0.3)
            translateentity(gamecamerapivot2, local2, local3, local4, $00)
            editorpoint(gamecamera2, entityx(gamecamerapivot2, $00), entityy(gamecamerapivot2, $00), entityz(gamecamerapivot2, $00))
        Else
            local10 = (millisecs() / $14)
            local6 = ((sin((Float (millisecs() / $0A))) * 10.0) + 20.0)
            local7 = (entityx(player2\Field4, $00) + (sin((Float local10)) * local6))
            local8 = (entityy(player2\Field4, $00) + 5.0)
            local9 = (entityz(player2\Field4, $00) + (cos((Float local10)) * local6))
            local0 = linepick(local7, 500.0, local9, 0.0, -510.0, 0.0, 0.0)
            local1 = (pickedy() + 8.0)
            If (local8 > local1) Then
                local1 = local8
            EndIf
            local2 = ((local7 - entityx(gamecamera2, $00)) * 0.2)
            local3 = ((local1 - entityy(gamecamera2, $00)) * 0.2)
            local4 = ((local9 - entityz(gamecamera2, $00)) * 0.2)
            translateentity(gamecamera2, local2, local3, local4, $00)
            tformpoint(0.0, 4.0, 0.0, player2\Field4, $00)
            local2 = ((tformedx() - entityx(gamecamerapivot2, $00)) * 0.9)
            local3 = ((tformedy() - entityy(gamecamerapivot2, $00)) * 0.9)
            local4 = ((tformedz() - entityz(gamecamerapivot2, $00)) * 0.9)
            translateentity(gamecamerapivot2, local2, local3, local4, $00)
            pointentity(gamecamera2, gamecamerapivot2, 0.0)
        EndIf
    EndIf
    If (gameevent <> $FFFFFFF5) Then
        playerupdate()
    EndIf
    worldupdate()
    powerupupdate()
    weaponupdate()
    emitterupdate()
    worldupdatesky(gamecamera)
    Return $00
End Function
