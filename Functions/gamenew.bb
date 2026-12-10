Function gamenew%(arg0%)
    Local local0%
    Local local1%
    Local local2.alphagadget
    Local local3.alphagadget
    Local local4%
    Local local5%
    Local local7%
    Local local8%
    Local local10.player
    Local local11%
    Local local12%
    Local local13#
    Local local14#
    Local local20%
    Local local21$
    Local local23%
    Local local24%
    Local local25%
    Local local26#
    Local local27%
    Local local29.player
    Local local30.player
    Local local31.player
    Local local32$
    Local local33%
    Local local34%
    Local local35%
    gametype = arg0
    gamedelete()
    For local0 = $00 To $03 Step $01
        gamesound(local0) = load3dsound((("Sounds\Sound" + (Str local0)) + ".wav"))
    Next
    gamecamerapivot = createpivot($00)
    gamecamera = createcamera($00)
    positionentity(gamecamera, 10.0, 30.0, 10.0, $00)
    cameraclsmode(gamecamera, $00, $01)
    If (menunumberplayers = $01) Then
        camerazoom(gamecamera, 1.5)
        cameraviewport(gamecamera, $00, $00, (Int ((Float graphicswidth()) * 0.5)), graphicsheight())
        gamecamerapivot2 = createpivot($00)
        gamecamera2 = createcamera($00)
        camerazoom(gamecamera2, 1.5)
        cameraclsmode(gamecamera2, $00, $01)
        positionentity(gamecamera2, 10.0, 30.0, 10.0, $00)
        cameraviewport(gamecamera2, (Int ((Float graphicswidth()) * 0.5)), $00, (Int ((Float graphicswidth()) * 0.5)), graphicsheight())
    EndIf
    local1 = createlistener(gamecamera, 0.1, 1.0, 1.0)
    alphainit($FFFFF000, $FFFFF000, $FFFFF000, $00, $00, $00, $00)
    gamemenuhandle = alphaguiload("Gfx\Game.gui", $00, $00, $00, $00)
    alphapointer("Gfx\pointer.png", $33, 1.0, 1.0)
    alphapointerhide()
    For local2 = Each alphagadget
        If (local2\Field2 <> "") Then
            alphasettext(local2\Field2, languagefindtext(local2\Field2), $FFFFFFFF)
        EndIf
    Next
    If (menunumberplayers = $00) Then
        local3 = alphagadget("speedometerarrow")
        local4 = createpivot(alphacamerapivot)
        positionentity(local4, (Float (local3\Field4 + (local3\Field6 Sar $01))), (Float (local3\Field5 + (local3\Field7 Sar $01))), 0.0, $00)
        entityparent(local3\Field17[$00], local4, $01)
        gamepowerup($00) = alphagadget("powerup0")
        hideentity(gamepowerup($00)\Field17[$00])
        alphasettext("powerupname0", "", $FFFFFFFF)
    Else
        local3 = alphagadget("speedometerarrow1")
        local4 = createpivot(alphacamerapivot)
        positionentity(local4, (Float (local3\Field4 + (local3\Field6 Sar $01))), (Float (local3\Field5 + (local3\Field7 Sar $01))), 0.0, $00)
        entityparent(local3\Field17[$00], local4, $01)
        local3 = alphagadget("speedometerarrow2")
        local5 = createpivot(alphacamerapivot)
        positionentity(local5, (Float (local3\Field4 + (local3\Field6 Sar $01))), (Float (local3\Field5 + (local3\Field7 Sar $01))), 0.0, $00)
        entityparent(local3\Field17[$00], local5, $01)
        gamepowerup($00) = alphagadget("powerup1")
        hideentity(gamepowerup($00)\Field17[$00])
        gamepowerup($01) = alphagadget("powerup2")
        hideentity(gamepowerup($01)\Field17[$00])
        alphasettext("powerupname1", "", $FFFFFFFF)
        alphasettext("powerupname2", "", $FFFFFFFF)
        alphamenuset("Main2")
    EndIf
    startlightcube($00) = createcube($00)
    scalemesh(startlightcube($00), 1.0, 2.5, 1.0)
    entitycolor(startlightcube($00), 0.0, 0.0, 0.0)
    startlightcube($01) = createsphere($0C, startlightcube($00))
    scalemesh(startlightcube($01), 0.4, 0.4, 0.4)
    positionentity(startlightcube($01), 0.0, 1.5, -1.0, $00)
    entitycolor(startlightcube($01), 255.0, 0.0, 0.0)
    startlightcube($02) = createsphere($0C, startlightcube($00))
    scalemesh(startlightcube($02), 0.4, 0.4, 0.4)
    positionentity(startlightcube($02), 0.0, 0.0, -1.0, $00)
    entitycolor(startlightcube($02), 255.0, 0.0, 0.0)
    startlightcube($03) = createsphere($0C, startlightcube($00))
    scalemesh(startlightcube($03), 0.4, 0.4, 0.4)
    positionentity(startlightcube($03), 0.0, -1.5, -1.0, $00)
    entitycolor(startlightcube($03), 0.0, 0.0, 0.0)
    For local0 = $00 To $02 Step $01
        startlight(local0) = loadsprite("Gfx\Particle1.png", $01, startlightcube(($01 + local0)))
        scalesprite(startlight(local0), 1.5, 1.5)
        spriteviewmode(startlight(local0), $02)
        moveentity(startlight(local0), 0.0, 0.0, -0.4)
        entityblend(startlight(local0), $03)
        entitycolor(startlight(local0), 255.0, 0.0, 0.0)
        entityalpha(startlight(local0), 0.0)
        entityblend(startlightcube(($01 + local0)), $01)
        entitycolor(startlightcube(($01 + local0)), 0.0, 0.0, 0.0)
    Next
    entitycolor(startlight($02), 0.0, 255.0, 0.0)
    moveentity(startlightcube($00), 0.0, 5.0, 14.0)
    entityparent(startlightcube($00), gamecamera, $00)
    emittersysteminit()
    powerupinit()
    weaponinit()
    objectinit()
    lightinit()
    playerinit()
    gamerace = (First gamerace)
    Select gametype
        Case $00
            player1 = playernew(player1name, player1character, $FF, $FF, $FF, $01)
            If (menunumberplayers = $01) Then
                player2 = playernew(player2name, player2character, $FF, $FF, $FF, $02)
            EndIf
            playeraddcomputers(($07 - menunumberplayers))
            Delete Each gamerace
            local7 = $00
            While (filetype(("Gfx\" + (Str local7))) = $01)
                local7 = (local7 + $01)
            Wend
            local7 = (local7 - $01)
            For local0 = $00 To local7 Step $01
                gamerace = (New gamerace)
                gamerace\Field0 = (Str local0)
                gamerace\Field1 = $05
            Next
            gamerace = (First gamerace)
        Case $01
            player1 = playernew(player1name, player1character, $FF, $FF, $FF, $01)
            If (menunumberplayers = $01) Then
                player2 = playernew(player2name, player2character, $FF, $FF, $FF, $02)
            EndIf
            playeraddcomputers($05)
    End Select
    If (menunumberplayers = $00) Then
        For local0 = $00 To $03 Step $01
            If (joytype(local0) > $00) Then
                player1\Field3 = local0
                Exit
            EndIf
        Next
    ElseIf (((playercontrol($00) = $01) And (playercontrol($01) = $01)) <> 0) Then
        local8 = $00
        For local0 = $00 To $03 Step $01
            If (joytype(local0) > $00) Then
                If (local8 = $00) Then
                    player1\Field3 = local0
                ElseIf (local8 = $01) Then
                    player2\Field3 = local0
                EndIf
                local8 = (local8 + $01)
            EndIf
        Next
    ElseIf (((playercontrol($00) = $01) And (playercontrol($01) = $00)) <> 0) Then
        For local0 = $00 To $03 Step $01
            If (joytype(local0) > $00) Then
                player1\Field3 = local0
                Exit
            EndIf
        Next
    ElseIf (((playercontrol($00) = $00) And (playercontrol($01) = $01)) <> 0) Then
        For local0 = $00 To $03 Step $01
            If (joytype(local0) > $00) Then
                player2\Field3 = local0
                Exit
            EndIf
        Next
    EndIf
    trackinit()
    Repeat
        objectdeleteall()
        powerupdeleteall()
        weapondeleteall()
        gameevent = $00
        Select gametype
            Case $00
                If (menunumberplayers = $00) Then
                    alphamenuset("Main1")
                Else
                    alphamenuset("Main2")
                EndIf
                trackload(("gfx\" + gamerace\Field0), $00)
            Case $01
                trackload(("Tracks\" + gamerace\Field0), $00)
                If (menunumberplayers = $00) Then
                    alphamenuset("Main1")
                Else
                    alphamenuset("Main2")
                EndIf
        End Select
        playertrackposition()
        If (menunumberplayers = $00) Then
            alphasettext("lap", ("Lap 1/" + (Str gamerace\Field1)), $FFFFFFFF)
            player1\Field2 = $01
            mapnew(gamecamera, 0.01)
            worldfogupdate(gamecamera)
            scaleentity(gamecamera, 1.0, 1.0, 1.0, $00)
        Else
            alphasettext("lap1", ("Lap 1/" + (Str gamerace\Field1)), $FFFFFFFF)
            player1\Field2 = $01
            alphasettext("lap2", ("Lap 1/" + (Str gamerace\Field1)), $FFFFFFFF)
            player2\Field2 = $02
            mapnew(gamecamera, 0.01)
            worldfogupdate(gamecamera)
            worldfogupdate(gamecamera2)
            positionentity(mapentity, -1.25, 1.0, 2.0, $00)
            scaleentity(gamecamera2, 1.0, 1.0, 1.0, $00)
        EndIf
        playerreset()
        showentity(startlightcube($00))
        For local0 = $00 To $02 Step $01
            entitycolor(startlight(local0), 255.0, 0.0, 0.0)
            entityalpha(startlight(local0), 0.0)
            entitycolor(startlightcube(($01 + local0)), 0.0, 0.0, 0.0)
        Next
        entitycolor(startlight($02), 0.0, 255.0, 0.0)
        tformpoint(0.0, 5.0, -7.0, player1\Field4, $00)
        positionentity(gamecamera, tformedx(), tformedy(), tformedz(), $01)
        tformpoint(0.0, 5.0, -4.0, player1\Field4, $00)
        positionentity(gamecamerapivot, tformedx(), tformedy(), tformedz(), $01)
        editorpoint(gamecamera, tformedx(), tformedy(), tformedz())
        hideentity(gamepowerup($00)\Field17[$00])
        alphasettext("powerupname0", "", $FFFFFFFF)
        If (menunumberplayers = $01) Then
            tformpoint(0.0, 5.0, -7.0, player2\Field4, $00)
            positionentity(gamecamera2, tformedx(), tformedy(), tformedz(), $01)
            tformpoint(0.0, 5.0, -4.0, player2\Field4, $00)
            positionentity(gamecamerapivot2, tformedx(), tformedy(), tformedz(), $01)
            editorpoint(gamecamera2, tformedx(), tformedy(), tformedz())
            hideentity(gamepowerup($01)\Field17[$00])
            alphasettext("powerupname1", "", $FFFFFFFF)
            alphasettext("powerupname2", "", $FFFFFFFF)
        EndIf
        gamestarttimer = (millisecs() + $3E8)
        updatenormals(track)
        For local10 = Each player
            If (local10\Field2 > $00) Then
                lightupdate(entityx(local10\Field4, $01), entityy(local10\Field4, $01), entityz(local10\Field4, $01))
            EndIf
        Next
        fadenew($00, $00, $00, $00)
        local11 = ($3E8 / gamefps)
        local12 = (millisecs() - local11)
        Repeat
            alphagui()
            local13 = sqr((((player1\Field20 * player1\Field20) + (player1\Field21 * player1\Field21)) + (player1\Field22 * player1\Field22)))
            local14 = ((local13 * 90.0) + -135.0)
            If (135.0 < local14) Then
                local14 = 135.0
            EndIf
            rotateentity(local4, 0.0, 0.0, local14, $00)
            If (menunumberplayers = $01) Then
                local13 = sqr((((player2\Field20 * player2\Field20) + (player2\Field21 * player2\Field21)) + (player2\Field22 * player2\Field22)))
                local14 = ((local13 * 90.0) + -135.0)
                If (135.0 < local14) Then
                    local14 = 135.0
                EndIf
                rotateentity(local5, 0.0, 0.0, local14, $00)
            EndIf
            Select gameevent
                Case $00
                    If (millisecs() > gamestarttimer) Then
                        gameevent = $01
                    EndIf
                Case $01,$02,$03
                    If (millisecs() > gamestarttimer) Then
                        Select gameevent
                            Case $01
                                entitycolor(startlightcube($01), 255.0, 0.0, 0.0)
                                entityalpha(startlight($00), 1.0)
                            Case $02
                                entitycolor(startlightcube($02), 255.0, 0.0, 0.0)
                                entityalpha(startlight($01), 1.0)
                            Case $03
                                entitycolor(startlightcube($03), 0.0, 255.0, 0.0)
                                entityalpha(startlight($02), 1.0)
                        End Select
                        gameevent = (gameevent + $01)
                        gamestarttimer = (millisecs() + $3E8)
                    EndIf
                Case $04
                    If (millisecs() > gamestarttimer) Then
                        hideentity(startlightcube($00))
                    EndIf
                    If (menunumberplayers = $00) Then
                        If (player1\Field42 > $00) Then
                            player1\Field2 = $00
                            gameevent = $05
                            gameupdatescores()
                            gameendtimer = (millisecs() + $DAC)
                            Select player1\Field38
                                Case $00
                                    alphasettext("placeposition", "1st", $FFFFFFFF)
                                    alphasettext("position", "1st", $FFFFFFFF)
                                Case $01
                                    alphasettext("placeposition", "2nd", $FFFFFFFF)
                                    alphasettext("position", "2nd", $FFFFFFFF)
                                Case $02
                                    alphasettext("placeposition", "3rd", $FFFFFFFF)
                                    alphasettext("position", "3rd", $FFFFFFFF)
                                Default
                                    alphasettext("placeposition", ((Str (player1\Field38 + $01)) + "th"), $FFFFFFFF)
                                    alphasettext("position", ((Str (player1\Field38 + $01)) + "th"), $FFFFFFFF)
                            End Select
                            alphashow("placeposition")
                        EndIf
                    Else
                        If (((player1\Field42 > $00) And (player2\Field42 > $00)) <> 0) Then
                            gameevent = $05
                            gameupdatescores()
                            gameendtimer = (millisecs() + $DAC)
                        EndIf
                        If (player1\Field42 > $00) Then
                            If (player1\Field2 > $00) Then
                                player1\Field2 = $00
                                Select player1\Field38
                                    Case $00
                                        alphasettext("placeposition1", "1st", $FFFFFFFF)
                                        alphasettext("position1", "1st", $FFFFFFFF)
                                    Case $01
                                        alphasettext("placeposition1", "2nd", $FFFFFFFF)
                                        alphasettext("position1", "2nd", $FFFFFFFF)
                                    Case $02
                                        alphasettext("placeposition1", "3rd", $FFFFFFFF)
                                        alphasettext("position1", "3rd", $FFFFFFFF)
                                    Default
                                        alphasettext("placeposition1", ((Str (player1\Field38 + $01)) + "th"), $FFFFFFFF)
                                        alphasettext("position1", ((Str (player1\Field38 + $01)) + "th"), $FFFFFFFF)
                                End Select
                                alphashow("placeposition1")
                            EndIf
                        EndIf
                        If (player2\Field42 > $00) Then
                            If (player2\Field2 > $00) Then
                                player2\Field2 = $00
                                Select player2\Field38
                                    Case $00
                                        alphasettext("placeposition2", "1st", $FFFFFFFF)
                                        alphasettext("position2", "1st", $FFFFFFFF)
                                    Case $01
                                        alphasettext("placeposition2", "2nd", $FFFFFFFF)
                                        alphasettext("position2", "2nd", $FFFFFFFF)
                                    Case $02
                                        alphasettext("placeposition2", "3rd", $FFFFFFFF)
                                        alphasettext("position2", "3rd", $FFFFFFFF)
                                    Default
                                        alphasettext("placeposition2", ((Str (player2\Field38 + $01)) + "th"), $FFFFFFFF)
                                        alphasettext("position2", ((Str (player2\Field38 + $01)) + "th"), $FFFFFFFF)
                                End Select
                                alphashow("placeposition2")
                            EndIf
                        EndIf
                    EndIf
                Case $05
                    If (millisecs() > gameendtimer) Then
                        mapdelete()
                        alphahide("placeposition")
                        alphahide("placeposition1")
                        alphahide("placeposition2")
                        gameupdatescoreboards()
                        alphamenuset("Raceover")
                        gameevent = $06
                        flushkeys()
                        flushjoy()
                    EndIf
                Case $06
                    If (menunumberplayers = $00) Then
                        local20 = (keyhit(playerkey($00, $04)) Or joyhit($01, player1\Field3))
                    Else
                        local20 = (((keyhit(playerkey($00, $04)) Or keyhit(playerkey($01, $04))) Or joyhit($01, player1\Field3)) Or joyhit($01, player2\Field3))
                    EndIf
                    If (local20 = $01) Then
                        If (gamerace = (First gamerace)) Then
                            fadenew($01, $00, $00, $00)
                        Else
                            alphamenuset("Score")
                            gameevent = $07
                            flushkeys()
                            flushjoy()
                        EndIf
                    EndIf
                Case $07
                    If (menunumberplayers = $00) Then
                        local20 = (keyhit(playerkey($00, $04)) Or joyhit($01, player1\Field3))
                    Else
                        local20 = (((keyhit(playerkey($00, $04)) Or keyhit(playerkey($01, $04))) Or joyhit($01, player1\Field3)) Or joyhit($01, player2\Field3))
                    EndIf
                    If (local20 = $01) Then
                        fadenew($01, $00, $00, $00)
                    EndIf
                Case $FFFFFFF6
                    If (menunumberplayers = $00) Then
                        local20 = (keyhit(playerkey($00, $04)) Or joyhit($01, player1\Field3))
                    Else
                        local20 = (((keyhit(playerkey($00, $04)) Or keyhit(playerkey($01, $04))) Or joyhit($01, player1\Field3)) Or joyhit($01, player2\Field3))
                    EndIf
                    If (local20 = $01) Then
                        If (menunumberplayers = $00) Then
                            alphamenuset("Main1")
                        Else
                            alphamenuset("Main2")
                        EndIf
                        gameevent = $00
                    EndIf
                Case $FFFFFFF5
                    local21 = alphagetreleased($00)
                    Select local21
                        Case "quitgame"
                            fadenew($01, $00, $00, $00)
                            local23 = $01
                        Case "quitback"
                            alphamenuset(gameeventmenuremember)
                            gameevent = gameeventremember
                            alphapointerhide()
                    End Select
            End Select
            If (gameevent <> $FFFFFFF5) Then
                If (keydown($01) <> 0) Then
                    gameeventmenuremember = alphamenuget($00)
                    alphamenuset("Quit")
                    gameeventremember = gameevent
                    gameevent = $FFFFFFF5
                    alphapointershow()
                EndIf
            EndIf
            Repeat
                local24 = (millisecs() - local12)
            Until (local24 <> 0)
            local25 = (local24 / local11)
            local26 = ((Float (local24 Mod local11)) / (Float local11))
            For local27 = $01 To local25 Step $01
                If (local27 = local25) Then
                    captureworld()
                EndIf
                local12 = (local12 + local11)
                gameupdate()
                updateworld(1.0)
            Next
            If (menunumberplayers = $00) Then
                emitterrender(gamecamera)
                renderworld(local26)
                fadeupdate()
            Else
                If (player2\Field45 = $00) Then
                    worldmaketrans(1.0)
                Else
                    worldmaketrans(0.15)
                EndIf
                showentity(gamecamera2)
                hideentity(gamecamera)
                worldupdatesky(gamecamera2)
                emitterrender(gamecamera2)
                renderworld(1.0)
                If (player1\Field45 = $00) Then
                    worldmaketrans(1.0)
                Else
                    worldmaketrans(0.15)
                EndIf
                showentity(gamecamera)
                hideentity(gamecamera2)
                emitterrender(gamecamera)
                worldupdatesky(gamecamera)
                renderworld(local26)
                fadeupdate()
            EndIf
            flip($00)
        Until (fadecomplete = $02)
        If (local23 = $01) Then
            Exit
        EndIf
        Select gametype
            Case $00
                gamerace = (After gamerace)
                If (gamerace = Null) Then
                    local29 = (First player)
                    local30 = (After local29)
                    local31 = (After local30)
                    local32 = local29\Field0
                    local33 = local29\Field1
                    local34 = local30\Field1
                    local35 = local31\Field1
                    gamedelete()
                    winnernew(local32, local33, local34, local35)
                    Exit
                EndIf
            Case $01
                gamerace = (After gamerace)
                If (gamerace = Null) Then
                    local29 = (First player)
                    local30 = (After local29)
                    local31 = (After local30)
                    local32 = local29\Field0
                    local33 = local29\Field1
                    local34 = local30\Field1
                    local35 = local31\Field1
                    gamedelete()
                    winnernew(local32, local33, local34, local35)
                    Exit
                EndIf
        End Select
    Forever
    alphaclear()
    gamedelete()
    Return $00
End Function
