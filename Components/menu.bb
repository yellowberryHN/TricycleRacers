Dialect "secure"

Type menucustommap
    Field Field0$
End Type

Global channel%
Global followplayer.player
Global gamevolume#
Global music%
Global musicvolume#
Global menuaddremovetrack%
Global menuallfiles$
Global menubackhandle%
Global menucamera%
Global menucamerapivot%
Global menuchangeplayertimer%
Global menucharacter%
Global menucharacter2%
Global menucharactercycle%
Global menucharactercycle2%
Global menucharacterhead%
Global menucharacterhead2%
Global menucharacterman%
Global menucharacterman2%
Global menucharacterpivot%
Global menucharacterpivot2%
Global menucustomaddednum%
Global menucustomlaps%
Global menucustommapsselected.menucustommap
Global menufile$
Global menufilepath$
Global menugametype%
Global menuhandle%
Global menulisten%
Global menunumberplayers%
Global menusceneskybox%
Global menuscreensavertimer%
Global menuscreensavertimeron%

menucustomlaps = 5

Function loadingscreen%()
    Local local0%
    local0 = loadimage("Gfx\Loading.png")
    midhandle(local0)
    If (local0 <> $00) Then
        drawimage(local0, (graphicswidth() Sar $01), (graphicsheight() Sar $01), $00)
        freeimage(local0)
    EndIf
    flip($01)
    Return $00
End Function

Function menucustommapsnext%()
    If (menucustommapsselected = Null) Then
        menucustommapsselected = (First menucustommap)
    EndIf
    If (menucustommapsselected = Null) Then
        Return $00
    EndIf
    menucustommapsselected = (After menucustommapsselected)
    If (menucustommapsselected = Null) Then
        menucustommapsselected = (First menucustommap)
    EndIf
    menuupdatecustommapsgadget(menucustommapsselected)
    Return $00
End Function

Function menucustommapsprev%()
    If (menucustommapsselected = Null) Then
        menucustommapsselected = (Last menucustommap)
    EndIf
    menucustommapsselected = (Before menucustommapsselected)
    If (menucustommapsselected = Null) Then
        menucustommapsselected = (Last menucustommap)
    EndIf
    menuupdatecustommapsgadget(menucustommapsselected)
    Return $00
End Function

Function menudefaultoptions%()
    gamevolume = 1.0
    playerkey($00, $00) = $C8
    playerkey($00, $01) = $CD
    playerkey($00, $02) = $D0
    playerkey($00, $03) = $CB
    playerkey($00, $04) = $9D
    playerkey($01, $00) = $11
    playerkey($01, $01) = $20
    playerkey($01, $02) = $1F
    playerkey($01, $03) = $1E
    playerkey($01, $04) = $1D
    playercontrol($00) = $00
    playercontrol($01) = $00
    Return $00
End Function

Function menudelete%()
    loadingscreen()
    mapdelete()
    alphaclear()
    If (menulisten <> $00) Then
        freeentity(menulisten)
        menulisten = $00
    EndIf
    If (menucharacterpivot <> $00) Then
        freeentity(menucharacterpivot)
        menucharacterpivot = $00
    EndIf
    If (menucamera <> $00) Then
        freeentity(menucamera)
        menucamera = $00
    EndIf
    If (menucamerapivot <> $00) Then
        freeentity(menucamerapivot)
        menucamerapivot = $00
    EndIf
    objectclear()
    powerupclear()
    weaponclear()
    trackclear()
    worlddelete()
    playerclear()
    playerdeleteall()
    emittersystemclear()
    menuscenedelete()
    Return $00
End Function

Function menufindfollowplayer.player(arg0%)
    Local local0%
    Local local1.player
    local0 = $00
    local1 = (First player)
    While (local0 < arg0)
        local1 = (After local1)
        If (local1 = Null) Then
            local1 = (First player)
        EndIf
        local0 = (local0 + $01)
    Wend
    Return local1
    Return Null
End Function

Function menugetgamerace.gamerace(arg0%)
    Local local0%
    Local local1.gamerace
    local0 = 0
    For local1 = Each gamerace
        If (arg0 = local0) Then
            Return local1
        EndIf
        local0 = (local0 + $01)
    Next
    Return Null
    Return Null
End Function

Function menuloadoptions%(arg0$)
    Local local0%
    Local local1%
    Local local2%
    local0 = openfile(arg0)
    If (local0 = $00) Then
        menudefaultoptions()
        Return $00
    EndIf
    If (readline(local0) <> "TrikeRacerOptions") Then
        menudefaultoptions()
        Return $00
    EndIf
    gamevolume = readfloat(local0)
    musicvolume = readfloat(local0)
    For local1 = $00 To $01 Step $01
        For local2 = $00 To $04 Step $01
            playerkey(local1, local2) = readint(local0)
        Next
    Next
    playercontrol($00) = readbyte(local0)
    playercontrol($01) = readbyte(local0)
    closefile(local0)
    Return $00
End Function

Function menunew%()
    Local local0%
    Local local1.player
    Local local2%
    Local local3%
    Local local4%
    Local local5%
    Local local6%
    Local local7%
    Local local8$
    Local local9$
    Local local10$
    Local local11$
    Local local13%
    Local local14%
    Local local15%
    Local local16%
    Local local17$
    Local local18%
    Local local19$
    Local local21%
    Local local22$
    Local local23.gamerace
    Local local27%
    Local local28%
    Local local29#
    Local local30%
    menudelete()
    menuloadoptions("Gfx\options")
    If (channel = 0) Then channel = playsound(music)
    ChannelVolume(channel, musicvolume)
    menunumberplayers = $00
    menucamerapivot = CreatePivot($00)
    menucamera = CreateCamera($00)
    PositionEntity(menucamera, 0.0, -40.0, -20.0, $00)
    CameraRange(menucamera, 1.0, 2096.0)
    PositionEntity(menucamerapivot, 256.0, 100.0, 256.0, $00)
    PositionEntity(menucamera, 256.0, 100.0, 256.0, $00)
    local0 = CreateSprite(menucamera)
    ScaleSprite(local0, 4.0, 3.0)
    PositionEntity(local0, 0.0, 0.0, 3.0, $00)
    EntityColor(local0, 128.0, 128.0, 128.0)
    EntityBlend(local0, $02)
    objectinit()
    worldnew($03, $00, $00)
    powerupinit()
    trackinit()
    weaponinit()
    emittersysteminit()
    menuscenenew()
    playerinit()
    playeraddcomputers(6)
    playertrackposition()
    gameevent = $04
    If (player1character = player2character) Then
        player1character = $00
        player2character = $01
    EndIf
    menucharacterpivot = CreatePivot(menucamera)
    menucharacter = CopyEntity(playerentity, menucharacterpivot)
    menucharacterman = GetChild(menucharacter, $01)
    EntityTexture(menucharacterman, playerbodytexture(player1character), $00, $00)
    menucharacterhead = GetChild(menucharacter, $05)
    FreeEntity(menucharacterhead)
    local2 = GetChild(menucharacter, $06)
    local3 = GetChild(menucharacter, $07)
    FreeEntity(local2)
    FreeEntity(local3)
    menucharacterhead = CreateSphere($18, menucharacter)
    ScaleEntity(menucharacterhead, 0.7, 0.7, 0.7, $00)
    RotateEntity(menucharacterhead, 0.0, 180.0, 0.0, $00)
    PositionEntity(menucharacterhead, 0.0, 2.4, 0.0, $00)
    EntityTexture(menucharacterhead, playerheadtexture(player1character), $00, $00)
    menucharactercycle = LoadMesh((("Models\trike" + (Str player1character)) + ".3ds"), menucharacter)
    RotateMesh(menucharactercycle, 90.0, 0.0, 0.0)
    RotateMesh(menucharactercycle, 0.0, 0.0, 180.0)
    ScaleMesh(menucharactercycle, 0.8, 0.8, 0.8)
    EntityParent(menucharactercycle, menucharacter, $01)
    EntityColor(menucharactercycle, (Float playercharacterr(player1character)), (Float playercharacterg(player1character)), (Float playercharacterb(player1character)))
    ScaleEntity(menucharacterpivot, 0.3, 0.3, 0.3, $00)
    RotateEntity(menucharacterpivot, -40.0, 0.0, 0.0, $00)
    HideEntity(menucharacterpivot)
    menucharacterpivot2 = CreatePivot(menucamera)
    menucharacter2 = CopyEntity(playerentity, menucharacterpivot2)
    menucharacterman2 = GetChild(menucharacter2, $01)
    EntityTexture(menucharacterman2, playerbodytexture(player2character), $00, $00)
    menucharacterhead2 = GetChild(menucharacter2, $05)
    FreeEntity(menucharacterhead2)
    local2 = GetChild(menucharacter2, $06)
    local3 = GetChild(menucharacter2, $07)
    FreeEntity(local2)
    FreeEntity(local3)
    menucharacterhead2 = CreateSphere($18, menucharacter2)
    ScaleEntity(menucharacterhead2, 0.7, 0.7, 0.7, $00)
    RotateEntity(menucharacterhead2, 0.0, 180.0, 0.0, $00)
    PositionEntity(menucharacterhead2, 0.0, 2.4, 0.0, $00)
    EntityTexture(menucharacterhead2, playerheadtexture(player2character), $00, $00)
    menucharactercycle2 = LoadMesh((("Models\trike" + (Str player2character)) + ".3ds"), menucharacter2)
    RotateMesh(menucharactercycle2, 90.0, 0.0, 0.0)
    RotateMesh(menucharactercycle2, 0.0, 0.0, 180.0)
    ScaleMesh(menucharactercycle2, 0.8, 0.8, 0.8)
    EntityParent(menucharactercycle2, menucharacter2, $01)
    EntityColor(menucharactercycle2, (Float playercharacterr(player2character)), (Float playercharacterg(player2character)), (Float playercharacterb(player2character)))
    ScaleEntity(menucharacterpivot2, 0.2, 0.2, 0.2, $00)
    RotateEntity(menucharacterpivot2, -40.0, 0.0, 0.0, $00)
    HideEntity(menucharacterpivot2)
    PositionEntity(menucharacterpivot2, 0.9, 0.15, 2.0, $00)
    menulisten = CreateListener(menucamera, 1.0, 1.0, 1.0)
    alphainit(-4096,-4096,-4096)
    menubackhandle = alphaguiload("Gfx\MainBack.gui")
    menuhandle = alphaguiload("Gfx\Main.gui")
    alphapointer("Gfx\pointer.png", $33, 1.0, 1.0)
    ClsColor($00, $00, $FF)
    playerupdate()
    worldupdate()
    worldupdatesky(menucamera)
    powerupupdate()
    weaponupdate()
    emitterupdate()
    emitterrender(menucamera)
    menuupdatecustommaps("Tracks\")
    menuupdatemaps()
    alphasettext("customlapslabel", (Str menucustomlaps), $FFFFFFFF)
    menuchangeplayertimer = (MilliSecs() + $2710)
    followplayer = menufindfollowplayer(Rand($05, $01))
    menuscreensavertimer = (MilliSecs() + $3A98)
    menuscreensavertimeron = $00
    For local4 = $00 To $01 Step $01
        For local5 = $00 To $04 Step $01
            alphasettext(((("keybind" + (Str local4)) + "_") + (Str local5)), playerfindkeyname(playerkey(local4, local5)), $FFFFFFFF)
        Next
    Next
    alphasetvalue("gvolume", (Str gamevolume), "/*-!#?%&/()")
    alphasetvalue("mvolume", (Str musicvolume), "/*-!#?%&/()")
    alphasetvalue("controlmode1", (Str playercontrol($00)), "/*-!#?%&/()")
    alphasetvalue("controlmode2", (Str playercontrol($01)), "/*-!#?%&/()")
    alphahide("mainbackdark2")
    alphahide("custommapremove")
    alphahide("custommapadd")
    If (player1name <> "") Then
        alphasetvalue("1playername", player1name, "/*-!#?%&/()")
        alphasetvalue("1playername2", player1name, "/*-!#?%&/()")
    EndIf
    If (player2name <> "") Then
        alphasetvalue("2playername", player2name, "/*-!#?%&/()")
    EndIf
    Delete Each gamerace
    fadenew($00, $00, $00, $00)
    local6 = ($3E8 / gamefps)
    local7 = (MilliSecs() - local6)
    Repeat
        If (MilliSecs() > menuchangeplayertimer) Then
            menuchangeplayertimer = (MilliSecs() + $2710)
            followplayer = menufindfollowplayer(Rand($05, $01))
        EndIf
        alphagui()
        local8 = alphamenuget(menuhandle)
        local9 = alphagettouched(menuhandle)
        local10 = alphagetreleased(menuhandle)
        If (local9 <> local11) Then
            alphasettext("description", languagefindtext(local9), $FFFFFFFF)
        EndIf
        local11 = local9
        Select local8
            Case "Main"
                If (local10 = "editor") Then
                    fadenew($01, $00, $00, $00)
                    local13 = $01
                EndIf
                If (local10 = "quit") Then
                    fadenew($01, $00, $00, $00)
                    local13 = $00
                EndIf
            Case "Options"
                gamevolume = (Float alphagetvalue("gvolume", $00))
                musicvolume = (Float alphagetvalue("mvolume", $00))
                ChannelVolume(channel, musicvolume)
                If (local10 = "gvolume" Or local10 = "mvolume") Then
                    menusaveoptions("Gfx\options")
                EndIf
                For local4 = $00 To $01 Step $01
                    For local5 = $00 To $04 Step $01
                        If (local10 = ((("key" + (Str local4)) + "_") + (Str local5))) Then
                            local14 = local4
                            local15 = local5
                            alphasettext("selectkey", languagefindtext("selectkey"), $FFFFFFFF)
                            alphamenuset("Presskey")
                        EndIf
                    Next
                Next
                playercontrol($00) = (Int alphagetvalue("controlmode1", $00))
                playercontrol($01) = (Int alphagetvalue("controlmode2", $00))
                If (local10 = "controlmode1") Then
                    menusaveoptions("Gfx\options")
                EndIf
                If (local10 = "controlmode2") Then
                    menusaveoptions("Gfx\options")
                EndIf
            Case "Presskey"
                If (KeyDown($01) <> 0) Then
                    alphamenuset("Options")
                    local16 = $01
                EndIf
                For local4 = $02 To $ED Step $01
                    If (KeyDown(local4) = $01) Then
                        playerkey(local14, local15) = local4
                        alphasettext(((("keybind" + (Str local14)) + "_") + (Str local15)), playerfindkeyname(local4), $FFFFFFFF)
                        alphamenuset("Options")
                        menusaveoptions("Gfx\options")
                    EndIf
                Next
            Case "Players"
                If (local9 = "1player") Then
                    menunumberplayers = $00
                ElseIf (local9 = "2players") Then
                    menunumberplayers = $01
                EndIf
            Case "Start"
                local17 = local10
                If (local17 = "0") Then
                EndIf
            Case "File"
                If (local10 = "file") Then
                    local18 = (Int alphagetvalue("file", $00))
                    menufile = alphagettext(menuallfiles, local18)
                    alphasetvalue("filename", menufile, "/*-!#?%&/()")
                EndIf
                If (local10 = "fileok") Then
                    local19 = (menufilepath + menufile)
                    If (FileType(local19) = $01) Then
                        alphamenuset("Select")
                    EndIf
                EndIf
            Case "Worldchampionship"
                menugametype = $00
                If (menunumberplayers = $00) Then
                    alphamenuset("1player")
                Else
                    alphamenuset("2player")
                EndIf
            Case "Customchampionship"
                menugametype = $01
                Select local10
                    Case "custommaps"
                        alphahide("custommapremove")
                        alphashow("custommapadd")
                        alphasetvalue("custommapsadded", "-1", "/*-!#?%&/()")
                        menuaddremovetrack = $00
                        local21 = (Int alphagetvalue("custommaps", $00))
                        local22 = alphagettext(alphagetvalue("custommaps", $01), local21)
                        If (local22 <> "") Then
                            trackloadbezier(("Tracks\" + local22))
                            mapnew(menucamera, 0.1)
                            EntityColor(mapentity, 255.0, 255.0, 255.0)
                            PositionEntity(mapentity, -0.5, 0.25, 2.0, $00)
                        EndIf
                    Case "custommapsadded"
                        alphahide("custommapadd")
                        alphashow("custommapremove")
                        alphasetvalue("custommaps", "-1", "/*-!#?%&/()")
                        menuaddremovetrack = $01
                        local21 = (Int alphagetvalue("custommapsadded", $00))
                        local22 = alphagettext(alphagetvalue("custommapsadded", $01), local21)
                        If (local22 <> "") Then
                            trackloadbezier(("Tracks\" + local22))
                            mapnew(menucamera, 0.1)
                            EntityColor(mapentity, 255.0, 255.0, 255.0)
                            PositionEntity(mapentity, -0.5, 0.25, 2.0, $00)
                        EndIf
                    Case "customup"
                        menucustommapsprev()
                    Case "customdown"
                        menucustommapsnext()
                    Case "custommapadd"
                        local21 = (Int alphagetvalue("custommaps", $00))
                        local22 = alphagettext(alphagetvalue("custommaps", $01), local21)
                        If (local22 <> "") Then
                            gameracenew(local22, menucustomlaps)
                            menuupdatemaps()
                        EndIf
                    Case "custommapremove"
                        local21 = (Int alphagetvalue("custommapsadded", $00))
                        local23 = menugetgamerace((menucustomaddednum + local21))
                        If (local23 <> Null) Then
                            gameracedelete(local23)
                            menuupdatemaps()
                            local21 = (Int alphagetvalue("custommapsadded", $00))
                            local22 = alphagettext(alphagetvalue("custommapsadded", $01), local21)
                            If (local22 <> "") Then
                                trackloadbezier(("Tracks\" + local22))
                                mapnew(menucamera, 0.1)
                                EntityColor(mapentity, 255.0, 255.0, 255.0)
                                PositionEntity(mapentity, -0.5, 0.25, 2.0, $00)
                            EndIf
                        EndIf
                    Case "addedup"
                        menuupdatemapsprev()
                    Case "addeddown"
                        menuupdatemapsnext()
                    Case "customlapinc"
                        menucustomlaps = (menucustomlaps + $01)
                        If (menucustomlaps > $14) Then
                            menucustomlaps = $01
                        EndIf
                        alphasettext("customlapslabel", (Str menucustomlaps), $FFFFFFFF)
                    Case "customlapdec"
                        menucustomlaps = (menucustomlaps - $01)
                        If (menucustomlaps < $01) Then
                            menucustomlaps = $14
                        EndIf
                        alphasettext("customlapslabel", (Str menucustomlaps), $FFFFFFFF)
                    Case "startrace"
                        If ((First gamerace) <> Null) Then
                            If (menunumberplayers = $00) Then
                                alphamenuset("1player")
                            Else
                                alphamenuset("2player")
                            EndIf
                        EndIf
                End Select
            Case "1player","2player"
                If (menunumberplayers = $00) Then
                    player1name = alphagetvalue("1playername", $00)
                Else
                    player1name = alphagetvalue("1playername2", $00)
                EndIf
                player2name = alphagetvalue("2playername", $00)
                Select local10
                    Case "back"
                        If (menugametype = $00) Then
                            alphamenuset("Start")
                        Else
                            alphamenuset("Customchampionship")
                        EndIf
                    Case "startrace"
                        fadenew($01, $00, $00, $00)
                        local13 = ($02 + menugametype)
                    Case "1playerleft"
                        Repeat
                            player1character = (player1character - $01)
                            If (player1character < $00) Then
                                player1character = $0A
                            EndIf
                        Until (((player1character <> player2character) Or (menunumberplayers = $00)) <> 0)
                        EntityTexture(menucharacterman, playerbodytexture(player1character), $00, $00)
                        EntityTexture(menucharacterhead, playerheadtexture(player1character), $00, $00)
                        If (menucharactercycle <> $00) Then
                            FreeEntity(menucharactercycle)
                        EndIf
                        menucharactercycle = LoadMesh((("Models\trike" + (Str player1character)) + ".3ds"), menucharacter)
                        RotateMesh(menucharactercycle, 90.0, 0.0, 0.0)
                        RotateMesh(menucharactercycle, 0.0, 0.0, 180.0)
                        ScaleMesh(menucharactercycle, 0.8, 0.8, 0.8)
                        EntityParent(menucharactercycle, menucharacter, $01)
                        EntityColor(menucharactercycle, (Float playercharacterr(player1character)), (Float playercharacterg(player1character)), (Float playercharacterb(player1character)))
                    Case "1playerright"
                        Repeat
                            player1character = (player1character + $01)
                            If (player1character > $0A) Then
                                player1character = $00
                            EndIf
                        Until (((player1character <> player2character) Or (menunumberplayers = $00)) <> 0)
                        EntityTexture(menucharacterman, playerbodytexture(player1character), $00, $00)
                        EntityTexture(menucharacterhead, playerheadtexture(player1character), $00, $00)
                        If (menucharactercycle <> $00) Then
                            FreeEntity(menucharactercycle)
                        EndIf
                        menucharactercycle = LoadMesh((("Models\trike" + (Str player1character)) + ".3ds"), menucharacter)
                        RotateMesh(menucharactercycle, 90.0, 0.0, 0.0)
                        RotateMesh(menucharactercycle, 0.0, 0.0, 180.0)
                        ScaleMesh(menucharactercycle, 0.8, 0.8, 0.8)
                        EntityParent(menucharactercycle, menucharacter, $01)
                        EntityColor(menucharactercycle, (Float playercharacterr(player1character)), (Float playercharacterg(player1character)), (Float playercharacterb(player1character)))
                    Case "2playerleft"
                        Repeat
                            player2character = (player2character - $01)
                            If (player2character < $00) Then
                                player2character = $0A
                            EndIf
                        Until (((player2character <> player1character) Or (menunumberplayers = $00)) <> 0)
                        EntityTexture(menucharacterman2, playerbodytexture(player2character), $00, $00)
                        EntityTexture(menucharacterhead2, playerheadtexture(player2character), $00, $00)
                        If (menucharactercycle2 <> $00) Then
                            FreeEntity(menucharactercycle2)
                        EndIf
                        menucharactercycle2 = LoadMesh((("Models\trike" + (Str player2character)) + ".3ds"), menucharacter2)
                        RotateMesh(menucharactercycle2, 90.0, 0.0, 0.0)
                        RotateMesh(menucharactercycle2, 0.0, 0.0, 180.0)
                        ScaleMesh(menucharactercycle2, 0.8, 0.8, 0.8)
                        EntityParent(menucharactercycle2, menucharacter2, $01)
                        EntityColor(menucharactercycle2, (Float playercharacterr(player2character)), (Float playercharacterg(player2character)), (Float playercharacterb(player2character)))
                    Case "2playerright"
                        Repeat
                            player2character = (player2character + $01)
                            If (player2character > $0A) Then
                                player2character = $00
                            EndIf
                        Until (((player2character <> player1character) Or (menunumberplayers = $00)) <> 0)
                        EntityTexture(menucharacterman2, playerbodytexture(player2character), $00, $00)
                        EntityTexture(menucharacterhead2, playerheadtexture(player2character), $00, $00)
                        If (menucharactercycle2 <> $00) Then
                            FreeEntity(menucharactercycle2)
                        EndIf
                        menucharactercycle2 = LoadMesh((("Models\trike" + (Str player2character)) + ".3ds"), menucharacter2)
                        RotateMesh(menucharactercycle2, 90.0, 0.0, 0.0)
                        RotateMesh(menucharactercycle2, 0.0, 0.0, 180.0)
                        ScaleMesh(menucharactercycle2, 0.8, 0.8, 0.8)
                        EntityParent(menucharactercycle2, menucharacter2, $01)
                        EntityColor(menucharactercycle2, (Float playercharacterr(player2character)), (Float playercharacterg(player2character)), (Float playercharacterb(player2character)))
                End Select
        End Select
        Select alphamenuout(menuhandle)
            Case "Customchampionship"
                If (mapentity <> $00) Then
                    mapdelete()
                EndIf
            Case "1player"
                HideEntity(menucharacterpivot)
                alphahide("mainbackdark2")
                alphashow("mainbackdark1")
            Case "2player"
                HideEntity(menucharacterpivot)
                HideEntity(menucharacterpivot2)
                alphahide("mainbackdark2")
                alphashow("mainbackdark1")
        End Select
        Select alphamenuin(menuhandle)
            Case "Customchampionship"
                menuupdatecustommaps("Tracks\")
                menuupdatemaps()
                alphasettext("customlapslabel", (Str menucustomlaps), $FFFFFFFF)
            Case "1player"
                ShowEntity(menucharacterpivot)
                ScaleEntity(menucharacterpivot, 5.0, 5.0, 5.0, $00)
                ScaleEntity(menucharacterpivot, 0.3, 0.3, 0.3, $00)
                PositionEntity(menucharacterpivot, 0.0, 0.15, 2.0, $00)
                alphahide("mainbackdark1")
                alphashow("mainbackdark2")
            Case "2player"
                ShowEntity(menucharacterpivot)
                ShowEntity(menucharacterpivot2)
                ScaleEntity(menucharacterpivot, (1.0 / 0.3), (1.0 / 0.3), (1.0 / 0.3), $00)
                ScaleEntity(menucharacterpivot, 0.2, 0.2, 0.2, $00)
                PositionEntity(menucharacterpivot, -0.9, 0.15, 2.0, $00)
                alphahide("mainbackdark1")
                alphashow("mainbackdark2")
        End Select
        If (local8 <> "Presskey") Then
            If ((KeyDown($01) And (local16 = $00)) <> 0) Then
                local16 = $01
                If (local8 = "Main") Then
                    fadenew($01, $00, $00, $00)
                    local13 = $00
                Else
                    alphamenuset("Main")
                    ShowEntity(local0)
                EndIf
            EndIf
            If (((KeyDown($01) = $00) And (local16 = $01)) <> 0) Then
                local16 = $00
            EndIf
        EndIf
        If (((MouseXSpeed() <> $00) Or (MouseYSpeed() <> $00)) <> 0) Then
            menuscreensavertimer = (MilliSecs() + $3A98)
            If (menuscreensavertimeron = $01) Then
                alphamenuset("Main")
                ShowEntity(local0)
                menuscreensavertimeron = $00
            EndIf
        EndIf
        If (menuscreensavertimeron = $00) Then
            If (MilliSecs() > menuscreensavertimer) Then
                If (local8 = "Main") Then
                    menuscreensavertimeron = $01
                    alphamenuset("Screensaver")
                    HideEntity(local0)
                EndIf
            EndIf
        EndIf
        Repeat
            local27 = (MilliSecs() - local7)
        Until (local27 <> 0)
        local28 = (local27 / local6)
        local29 = ((Float (local27 Mod local6)) / (Float local6))
        For local30 = $01 To local28 Step $01
            If (local30 = local28) Then
                CaptureWorld()
            EndIf
            local7 = (local7 + local6)
            menuupdate()
            UpdateWorld(1.0)
        Next
        RenderWorld(local29)
        fadeupdate()

        Flip($00)
    Until (fadecomplete = $02)
    If (local13 = $00) Then
        End()
    EndIf
    menudelete()
    Return local13
    Return $00
End Function

Function menusaveoptions%(arg0$)
    Local local0%
    Local local1%
    Local local2%
    local0 = writefile(arg0)
    If (local0 = $00) Then
        Return $00
    EndIf
    writeline(local0, "TrikeRacerOptions")
    writefloat(local0, gamevolume)
    writefloat(local0, musicvolume)
    For local1 = $00 To $01 Step $01
        For local2 = $00 To $04 Step $01
            writeint(local0, playerkey(local1, local2))
        Next
    Next
    writebyte(local0, playercontrol($00))
    writebyte(local0, playercontrol($01))
    closefile(local0)
    Return $00
End Function

Function menuscenedelete%()
    trackdelete()
    Return $00
End Function

Function menuscenenew%()
    trackload("Gfx\mt", $00)
    entitypickmode(track, $02, $01)
    Return $00
End Function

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

Function menuupdatecustommaps%(arg0$)
    Local local0%
    Local local1$
    Local local2.menucustommap
    Local local3%
    Local local4$
    alphasetvalue("custommaps", "-1", "")
    local0 = readdir(arg0)
    local1 = ""
    Delete Each menucustommap
    local2 = (New menucustommap)
    local3 = 0
    Repeat
        local4 = nextfile(local0)
        If (local4 = "") Then
            Exit
        EndIf
        If (((local4 <> ".") And (local4 <> "..")) <> 0) Then
            local2\Field0 = ((local2\Field0 + local4) + "|")
            local3 = (local3 + $01)
            If (local3 >= $0A) Then
                local3 = $00
                local2 = (New menucustommap)
            EndIf
        EndIf
    Forever
    If (len(local2\Field0) <= $01) Then
        Delete (Last menucustommap)
    EndIf

    If (menucustommapsselected = Null) Then
        menucustommapsselected = (First menucustommap)
    EndIf
    menuupdatecustommapsgadget(menucustommapsselected)

    If ((((First menucustommap) = Null) Or ((First menucustommap) = (Last menucustommap))) <> 0) Then
        alphahide("customup")
        alphahide("customdown")
    Else
        alphashow("customup")
        alphashow("customdown")
    EndIf

    Return $00
End Function

Function menuupdatecustommapsgadget%(arg0.menucustommap)
    If (arg0 = Null) Then
        alphasetvalue("custommaps", "-1", "")
        Return $00
    EndIf
    If (arg0\Field0 <> "") Then
        alphasetvalue("custommaps", "-1", left(arg0\Field0, (len(arg0\Field0) - $01)))
    Else
        alphasetvalue("custommaps", "-1", "")
    EndIf
    Return $00
End Function

Function menuupdatefile%(arg0$)
    Local local0%
    Local local1$
    menufilepath = arg0
    local0 = readdir(arg0)
    menuallfiles = ""
    Repeat
        local1 = nextfile(local0)
        If (local1 = "") Then
            Exit
        EndIf
        If (((local1 <> ".") And (local1 <> "..")) <> 0) Then
            menuallfiles = ((menuallfiles + local1) + "|")
        EndIf
    Forever
    If (menuallfiles <> "") Then
        alphasetvalue("file", "0", left(menuallfiles, (len(menuallfiles) - $01)))
        menufile = alphagettext(menuallfiles, $00)
        alphasetvalue("filename", menufile, "/*-!#?%&/()")
    Else
        alphasetvalue("file", "0", "")
        menufile = ""
        alphasetvalue("filename", menufile, "/*-!#?%&/()")
    EndIf
    Return $00
End Function

Function menuupdatemaps%()
    Local local0%
    Local local1.gamerace
    Local local2$
    Local local3%
    local0 = $00
    For local1 = Each gamerace
        local0 = (local0 + $01)
    Next
    If (local0 > $0A) Then
        alphashow("addedup")
        alphashow("addeddown")
    Else
        alphahide("addedup")
        alphahide("addeddown")
        menucustomaddednum = $00
    EndIf
    local2 = ""
    local0 = $00
    local3 = $00
    local1 = menugetgamerace(menucustomaddednum)
    local0 = $00
    While (((local1 <> Null) And (local0 <= $09)) <> 0)
        local2 = ((local2 + local1\Field0) + "|")
        local1 = (After local1)
        local0 = (local0 + $01)
    Wend
    If (local2 <> "") Then
        alphasetvalue("custommapsadded", (Str (menuaddremovetrack - $01)), left(local2, (len(local2) - $01)))
    Else
        alphasetvalue("custommapsadded", "-1", "")
    EndIf
    Return $00
End Function

Function menuupdatemapsnext%()
    Local local0%
    Local local1.gamerace
    local0 = $00
    For local1 = Each gamerace
        local0 = (local0 + $01)
    Next
    If (local0 >= $0A) Then
        menucustomaddednum = (menucustomaddednum + $01)
        If (menucustomaddednum >= (local0 - $0A)) Then
            menucustomaddednum = (local0 - $0A)
        EndIf
    EndIf
    menuupdatemaps()
    Return $00
End Function

Function menuupdatemapsprev%()
    menucustomaddednum = (menucustomaddednum - $01)
    If (menucustomaddednum < $00) Then
        menucustomaddednum = $00
    EndIf
    menuupdatemaps()
    Return $00
End Function
