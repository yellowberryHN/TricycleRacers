Function editornew%()
    Local local0%
    Local local1%
    Local local2%
    Local local3%
    Local local4%
    Local local5%
    Local local6.alphagadget
    Local local7%
    Local local8%
    Local local9%
    Local local10%
    Local local11%
    Local local12%
    Local local13%
    Local local14%
    Local local15.alphagadget
    Local local16$
    Local local17$
    Local local18$
    Local local19$
    Local local20$
    Local local22%
    Local local24.bezier
    Local local25%
    Local local26%
    Local local27%
    Local local28%
    Local local29%
    Local local30$
    Local local31%
    Local local33%
    Local local34.bezier
    Local local35%
    Local local36#
    Local local37#
    Local local38#
    Local local39#
    Local local40#
    Local local41#
    Local local43%
    Local local45%
    Local local46#
    Local local47#
    Local local48%
    Local local49%
    Local local50#
    Local local52#
    Local local53#
    Local local54%
    Local local55%
    Local local56#
    Local local57#
    Local local58#
    Local local59%
    Local local61.bezier
    Local local62#
    Local local63#
    Local local64#
    Local local65#
    Local local66#
    Local local67#
    Local local68#
    Local local69.obj
    Local local70#
    editordelete()
    editortracklighttype = $FFFFFFFF
    editorground = createmesh($00)
    editorgroundbrush = loadbrush("Gfx\editorground.png", $09, 1.0, 1.0)
    local0 = createsurface(editorground, editorgroundbrush)
    local1 = addvertex(local0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0)
    addvertex(local0, 1024.0, 0.0, 0.0, 32.0, 0.0, 1.0)
    addvertex(local0, 1024.0, 0.0, 1024.0, 32.0, 32.0, 1.0)
    addvertex(local0, 0.0, 0.0, 1024.0, 0.0, 32.0, 1.0)
    addtriangle(local0, local1, (local1 + $02), (local1 + $01))
    addtriangle(local0, local1, (local1 + $03), (local1 + $02))
    updatenormals(editorground)
    entityalpha(editorground, 0.0)
    editorgroundtexture = getbrushtexture(editorgroundbrush, $00)
    scaletexture(editorgroundtexture, 8.0, 8.0)
    objectinit()
    xpos = 512.0
    zpos = 512.0
    zoom = 30.0
    editorcamerapivot = createpivot($00)
    editorcamera = createcamera(editorcamerapivot)
    camerarange(editorcamera, 1.0, 4096.0)
    positionentity(editorcamera, 0.0, 0.0, (- zoom), $00)
    alphainit($FFFFF000, $FFFFF000, $FFFFF000, $00, $00, $00, $00)
    menuhandle = alphaguiload("Gfx\Editor.gui", $00, $00, $00, $00)
    local2 = alphaguiload("Gfx\ToolTip.gui", $00, $00, $00, $00)
    alphapointer("Gfx\pointer.png", $33, 1.0, 1.0)
    local3 = $00
    local4 = $00
    While (((local5 <= maxobjects) And (local4 < $0A)) <> 0)
        local6 = alphagadget(("objectimage" + (Str local4)))
        If ((local3 + local4) <= maxobjects) Then
            If (objectpreview((local3 + local4)) <> $00) Then
                entitytexture(local6\Field17[$00], objectpreview((local3 + local4)), $00, $00)
            EndIf
        EndIf
        local4 = (local4 + $01)
    Wend
    menufile = ""
    rotx = 45.0
    roty = 45.0
    zoom = 300.0
    xpos = 512.0
    zpos = 512.0
    rotateentity(editorcamerapivot, rotx, roty, 0.0, $00)
    positionentity(editorcamera, 0.0, 0.0, (- zoom), $00)
    positionentity(editorcamerapivot, xpos, 0.0, zpos, $00)
    local7 = $00
    local8 = $00
    local6 = alphagadget("skyimage")
    If (editorskytexture <> $00) Then
        freetexture(editorskytexture)
        editorskytexture = $00
    EndIf
    editorskytexture = loadtexture((("Gfx\sky" + (Str local9)) + ".png"), $01)
    entitytexture(local6\Field17[$00], editorskytexture, $00, $00)
    local10 = $01
    local11 = $00
    local12 = $00
    local13 = $01
    emittersysteminit()
    worldnew($03, $00, $00)
    lightinit()
    powerupinit()
    trackinit()
    trackresetnew()
    editorupdateimages()
    local6 = alphagadget("poweruptypeimage")
    If (poweruptexturegui(local14) <> $00) Then
        entitytexture(local6\Field17[$00], poweruptexturegui(local14), $00, $00)
    EndIf
    flushkeys()
    local15 = alphagadget("tooltip")
    fadenew($00, $00, $00, $00)
    Repeat
        alphagui()
        local16 = alphamenuget($00)
        local17 = alphagetpressed($00)
        local18 = alphagetreleased($00)
        local19 = alphagettouched($00)
        If (local19 <> local20) Then
            alphasettext("description", languagefindtext(local19), $FFFFFFFF)
            alphamove("tooltip", mousex(), mousey())
            alphasettext("tooltip", languagefindtext(local19), $FFFFFFFF)
            If (local15\Field21 <> $00) Then
                entityorder(local15\Field21, $FFFFFE0C)
            EndIf
        EndIf
        local20 = local19
        Select local16
            Case "Front"
                For local22 = $00 To $05 Step $01
                    If (local18 = ("button" + (Str local22))) Then
                        local7 = local22
                        Select local7
                            Case $00
                            Case $01
                            Case $02
                                entitypickmode(track, $00, $01)
                                entitypickmode(worldterrain, $02, $01)
                            Case $03
                                entitypickmode(track, $00, $01)
                                entitypickmode(worldterrain, $02, $01)
                                For local24 = Each bezier
                                    For local25 = $00 To $03 Step $01
                                        showentity(local24\Field3[local25])
                                    Next
                                Next
                                tracklighttype = $FFFFFFFF
                                trackupdate()
                                entitytexture(worldterrain, editorgroundtexture, $00, $00)
                                entitypickmode(worldterrain, $00, $01)
                            Case $04
                                entitypickmode(track, $00, $01)
                                entitypickmode(worldterrain, $02, $01)
                            Case $05
                                entitypickmode(track, $02, $01)
                                entitypickmode(worldterrain, $00, $01)
                        End Select
                        If (local7 <> $03) Then
                            For local24 = Each bezier
                                For local25 = $00 To $03 Step $01
                                    hideentity(local24\Field3[local25])
                                Next
                            Next
                            If (local26 = $03) Then
                                tracklighttype = editortracklighttype
                                trackupdate()
                            EndIf
                            entitytexture(worldterrain, worldgroundtexture, $00, $00)
                        EndIf
                        local26 = local7
                        For local27 = $00 To $05 Step $01
                            If (local27 = local22) Then
                                alphalayershow((Str local27))
                            Else
                                alphalayerhide((Str local27))
                            EndIf
                        Next
                    EndIf
                Next
                For local22 = $00 To $0B Step $01
                    If (local18 = ("object" + (Str local22))) Then
                        local12 = (local22 + local3)
                    EndIf
                Next
                local28 = (Int alphagetvalue("modify", $00))
                If (local18 = "pardown") Then
                    local13 = (local13 - $01)
                    If (local13 < $01) Then
                        local13 = $01
                    EndIf
                    alphasettext("par", (Str local13), $FFFFFFFF)
                EndIf
                If (local18 = "parup") Then
                    local13 = (local13 + $01)
                    If (local13 > $14) Then
                        local13 = $14
                    EndIf
                    alphasettext("par", (Str local13), $FFFFFFFF)
                EndIf
            Case "New"
                If (local18 = "new") Then
                    trackresetnew()
                    alphamenuset("Front")
                    menufile = ""
                EndIf
            Case "Loadsave"
                If (local18 = "file") Then
                    local29 = (Int alphagetvalue("file", $00))
                    menufile = alphagettext(menuallfiles, local29)
                    alphasetvalue("filename", menufile, "/*-!#?%&/()")
                EndIf
                menufile = alphagetvalue("filename", $00)
                If (local18 = "fileok") Then
                    local30 = (menufilepath + menufile)
                    If (editorloadsave = $00) Then
                        If (filetype(local30) = $01) Then
                            trackload(local30, $00)
                            For local24 = Each bezier
                                bezieraddto(local24)
                                For local25 = $00 To $03 Step $01
                                    hideentity(local24\Field3[local25])
                                Next
                            Next
                            curbezier = (Last bezier)
                            alphamenuset("Front")
                            local10 = local31
                            local11 = $00
                            editorupdateimages()
                        EndIf
                    ElseIf (menufile <> "") Then
                        tracksave(local30)
                        alphamenuset("Front")
                    EndIf
                EndIf
            Case "Quit"
                If (local18 = "quiteditor") Then
                    fadenew($01, $00, $00, $00)
                EndIf
                If (keyhit($01) > $00) Then
                    fadenew($01, $00, $00, $00)
                EndIf
        End Select
        Select local7
            Case $00
                If (local18 = "load") Then
                    menuupdatefile("Tracks\")
                    alphamenuset("Loadsave")
                    editorloadsave = $00
                EndIf
                If (local18 = "saveas") Then
                    menuupdatefile("Tracks\")
                    alphamenuset("Loadsave")
                    editorloadsave = $01
                    alphasetvalue("filename", "", "/*-!#?%&/()")
                EndIf
                If (local18 = "save") Then
                    If (menufile = "") Then
                        menuupdatefile("Tracks\")
                        alphamenuset("Loadsave")
                        editorloadsave = $01
                        alphasetvalue("filename", "", "/*-!#?%&/()")
                    Else
                        local30 = (menufilepath + menufile)
                        tracksave(local30)
                    EndIf
                EndIf
            Case $01
                If (local18 = "sky") Then
                    tracksky = (tracksky + $01)
                    If (tracksky > $07) Then
                        tracksky = $00
                    EndIf
                    local6 = alphagadget("skyimage")
                    If (editorskytexture <> $00) Then
                        freetexture(editorskytexture)
                        editorskytexture = $00
                    EndIf
                    editorskytexture = loadtexture((("Gfx\sky" + (Str tracksky)) + ".png"), $01)
                    If (editorskytexture <> $00) Then
                        entitytexture(local6\Field17[$00], editorskytexture, $00, $00)
                    EndIf
                    worldnew(tracksky, trackground, $01)
                EndIf
                If (local18 = "trackground") Then
                    trackbrush = (trackbrush + $01)
                    If (trackbrush > $08) Then
                        trackbrush = $00
                    EndIf
                    trackloadtextures()
                    trackupdate()
                    local6 = alphagadget("trackgroundimage")
                    If (tracktexture <> $00) Then
                        local33 = getbrushtexture(tracktexture, $00)
                        If (local33 <> $00) Then
                            entitytexture(local6\Field17[$00], local33, $00, $00)
                        EndIf
                    EndIf
                EndIf
                If (local18 = "trackwall") Then
                    trackbrushwall = (trackbrushwall + $01)
                    If (trackbrushwall > $04) Then
                        trackbrushwall = $00
                    EndIf
                    trackloadtextures()
                    trackupdate()
                    local6 = alphagadget("trackwallimage")
                    If (trackwalltexture <> $00) Then
                        local33 = getbrushtexture(trackwalltexture, $00)
                        If (local33 <> $00) Then
                            entitytexture(local6\Field17[$00], local33, $00, $00)
                        EndIf
                    EndIf
                EndIf
                If (local18 = "tracklights") Then
                    tracklighttype = (tracklighttype + $01)
                    If (tracklighttype > $03) Then
                        tracklighttype = $FFFFFFFF
                    EndIf
                    editortracklighttype = tracklighttype
                    local6 = alphagadget("tracklightsimage")
                    If (tracklighttype = $FFFFFFFF) Then
                        entityblend(local6\Field17[$00], $00)
                    Else
                        If (editortracklighttexture <> $00) Then
                            freetexture(editortracklighttexture)
                            editortracklighttexture = $00
                        EndIf
                        editortracklighttexture = loadtexture((("Gfx\light" + (Str tracklighttype)) + ".png"), $01)
                        If (editortracklighttexture <> $00) Then
                            entitytexture(local6\Field17[$00], editortracklighttexture, $00, $00)
                            entityblend(local6\Field17[$00], $01)
                        EndIf
                    EndIf
                    trackupdate()
                EndIf
            Case $02
                local8 = (Int alphagetvalue("brushdir", $00))
            Case $03
                If (local18 = "newpiece") Then
                    local34 = (Last bezier)
                    local35 = createpivot($00)
                    positionentity(local35, local34\Field0[$01], 1.0, local34\Field2[$01], $00)
                    rotateentity(local35, 0.0, tracklastangle, 0.0, $00)
                    tformpoint(0.0, 0.0, 33.33, local35, $00)
                    local36 = tformedx()
                    local37 = tformedz()
                    tformpoint(0.0, 0.0, 100.0, local35, $00)
                    local38 = tformedx()
                    local39 = tformedz()
                    tformpoint(0.0, 0.0, 66.66, local35, $00)
                    local40 = tformedx()
                    local41 = tformedz()
                    freeentity(local35)
                    curbezier = beziernew(local34\Field0[$01], local34\Field2[$01], local36, local37, local38, local39, local40, local41)
                    bezierconnect()
                    trackupdate()
                EndIf
                If (local18 = "deletepiece") Then
                    If (curbezier <> Null) Then
                        If (curbezier <> (First bezier)) Then
                            bezierdelete(curbezier)
                            curbezier = (Last bezier)
                            bezierconnect()
                            trackupdate()
                        EndIf
                    EndIf
                EndIf
            Case $04
                If (local18 = "objectup") Then
                    local3 = (local3 - $02)
                    If (local3 < $00) Then
                        local3 = $00
                    EndIf
                    local4 = $00
                    While (((local4 <= maxobjects) And (local4 < $0A)) <> 0)
                        local6 = alphagadget(("objectimage" + (Str local4)))
                        If ((local3 + local4) <= maxobjects) Then
                            If (objectpreview((local3 + local4)) <> $00) Then
                                entitytexture(local6\Field17[$00], objectpreview((local3 + local4)), $00, $00)
                            EndIf
                        EndIf
                        local4 = (local4 + $01)
                    Wend
                ElseIf (local18 = "objectdown") Then
                    local3 = (local3 + $02)
                    If (local3 > (maxobjects - $09)) Then
                        local3 = (maxobjects - $09)
                    EndIf
                    If (local3 < $00) Then
                        local3 = $00
                    EndIf
                    local4 = $00
                    While (((local4 <= maxobjects) And (local4 < $0A)) <> 0)
                        local6 = alphagadget(("objectimage" + (Str local4)))
                        If ((local3 + local4) <= maxobjects) Then
                            If (objectpreview((local3 + local4)) <> $00) Then
                                entitytexture(local6\Field17[$00], objectpreview((local3 + local4)), $00, $00)
                            EndIf
                        EndIf
                        local4 = (local4 + $01)
                    Wend
                EndIf
            Case $05
                If (local18 = "poweruptype") Then
                    local14 = (local14 + $01)
                    If (local14 > powerupmax) Then
                        local14 = $00
                    EndIf
                    local6 = alphagadget("poweruptypeimage")
                    If (poweruptexturegui(local14) <> $00) Then
                        entitytexture(local6\Field17[$00], poweruptexturegui(local14), $00, $00)
                    EndIf
                    flushmouse()
                EndIf
        End Select
        editorupdatecamera()
        worldupdate()
        worldupdatesky(editorcamera)
        If (local16 = "Front") Then
            If (((alphaguistate($00) = $01) Or (alphaguistate($00) = $02)) = 0) Then
                Select local7
                    Case $01
                    Case $02
                        If (mousedown($01) <> 0) Then
                            local43 = $01
                            Select click
                                Case $00
                                    local45 = camerapick(editorcamera, (Float mousex()), (Float mousey()))
                                    If (local45 = worldterrain) Then
                                        local46 = (pickedx() / 4.0)
                                        local47 = (pickedz() / 4.0)
                                        local48 = mousex()
                                        local49 = mousey()
                                        local50 = terrainheight(worldterrain, (Int local46), (Int local47))
                                        Select local8
                                            Case $00
                                                click = $00
                                                local52 = (((Float alphagetvalue("brushsize", $00)) * 10.0) + 5.0)
                                                local53 = (local52 / 2.0)
                                                For local54 = (Int (local46 - local53)) To (Int (local46 + local53)) Step $01
                                                    For local55 = (Int (local47 - local53)) To (Int (local47 + local53)) Step $01
                                                        If (((((local54 >= $05) And (local54 <= $FA)) And (local55 >= $05)) And (local55 <= $FA)) <> 0) Then
                                                            local56 = ((Float local54) - local46)
                                                            local57 = ((Float local55) - local47)
                                                            local58 = sqr(((local56 * local56) + (local57 * local57)))
                                                            If (local53 > local58) Then
                                                                worldheight(local54, local55) = (worldheight(local54, local55) - ((1.0 - (local58 / local53)) / 60.0))
                                                                If (0.0 > worldheight(local54, local55)) Then
                                                                    worldheight(local54, local55) = 0.0
                                                                EndIf
                                                                If (1.0 < worldheight(local54, local55)) Then
                                                                    worldheight(local54, local55) = 1.0
                                                                EndIf
                                                                modifyterrain(worldterrain, local54, local55, worldheight(local54, local55), $01)
                                                            EndIf
                                                        EndIf
                                                    Next
                                                Next
                                            Case $01
                                                click = $00
                                                local52 = (((Float alphagetvalue("brushsize", $00)) * 10.0) + 5.0)
                                                local53 = (local52 / 2.0)
                                                For local54 = (Int (local46 - local53)) To (Int (local46 + local53)) Step $01
                                                    For local55 = (Int (local47 - local53)) To (Int (local47 + local53)) Step $01
                                                        If (((((local54 >= $05) And (local54 <= $FA)) And (local55 >= $05)) And (local55 <= $FA)) <> 0) Then
                                                            local56 = ((Float local54) - local46)
                                                            local57 = ((Float local55) - local47)
                                                            local58 = sqr(((local56 * local56) + (local57 * local57)))
                                                            If (local53 > local58) Then
                                                                worldheight(local54, local55) = (((1.0 - (local58 / local53)) / 60.0) + worldheight(local54, local55))
                                                                If (0.0 > worldheight(local54, local55)) Then
                                                                    worldheight(local54, local55) = 0.0
                                                                EndIf
                                                                If (1.0 < worldheight(local54, local55)) Then
                                                                    worldheight(local54, local55) = 1.0
                                                                EndIf
                                                                modifyterrain(worldterrain, local54, local55, worldheight(local54, local55), $01)
                                                            EndIf
                                                        EndIf
                                                    Next
                                                Next
                                            Case $02
                                                click = $01
                                        End Select
                                    EndIf
                                Case $01
                                    local45 = camerapick(editorcamera, (Float mousex()), (Float mousey()))
                                    If (local45 = worldterrain) Then
                                        local46 = (pickedx() / 4.0)
                                        local47 = (pickedz() / 4.0)
                                        local48 = mousex()
                                        local49 = mousey()
                                        local52 = (((Float alphagetvalue("brushsize", $00)) * 10.0) + 5.0)
                                        local53 = (local52 / 2.0)
                                        For local54 = (Int (local46 - local53)) To (Int (local46 + local53)) Step $01
                                            For local55 = (Int (local47 - local53)) To (Int (local47 + local53)) Step $01
                                                If (((((local54 >= $05) And (local54 <= $FA)) And (local55 >= $05)) And (local55 <= $FA)) <> 0) Then
                                                    local56 = ((Float local54) - local46)
                                                    local57 = ((Float local55) - local47)
                                                    local58 = sqr(((local56 * local56) + (local57 * local57)))
                                                    If (local53 > local58) Then
                                                        If (local50 > worldheight(local54, local55)) Then
                                                            worldheight(local54, local55) = (((1.0 - (local58 / local53)) / 60.0) + worldheight(local54, local55))
                                                            If (local50 < worldheight(local54, local55)) Then
                                                                worldheight(local54, local55) = local50
                                                            EndIf
                                                        Else
                                                            worldheight(local54, local55) = (worldheight(local54, local55) - ((1.0 - (local58 / local53)) / 60.0))
                                                            If (local50 > worldheight(local54, local55)) Then
                                                                worldheight(local54, local55) = local50
                                                            EndIf
                                                        EndIf
                                                        If (0.0 > worldheight(local54, local55)) Then
                                                            worldheight(local54, local55) = 0.0
                                                        EndIf
                                                        If (1.0 < worldheight(local54, local55)) Then
                                                            worldheight(local54, local55) = 1.0
                                                        EndIf
                                                        modifyterrain(worldterrain, local54, local55, worldheight(local54, local55), $01)
                                                    EndIf
                                                EndIf
                                            Next
                                        Next
                                    EndIf
                            End Select
                        EndIf
                        If (((mousedown($01) = $00) And (click = $01)) <> 0) Then
                            click = $00
                        EndIf
                        If (((mousedown($01) = $00) And (local43 = $01)) <> 0) Then
                            trackupdate()
                            objectreposition()
                            entitypickmode(track, $02, $01)
                            powerupreposition()
                            entitypickmode(track, $00, $01)
                            local43 = $00
                        EndIf
                    Case $03
                        If (mousedown($01) <> 0) Then
                            Select local59
                                Case $00
                                    local61 = bezierselect(editorcamera, mousex(), mousey())
                                    If (local61 <> Null) Then
                                        curbezier = local61
                                        local59 = $01
                                        For local24 = Each bezier
                                            For local22 = $00 To $03 Step $01
                                                entitypickmode(local24\Field3[local22], $00, $01)
                                            Next
                                        Next
                                        entitypickmode(track, $00, $01)
                                        entitypickmode(worldterrain, $02, $01)
                                    EndIf
                                Case $01
                                    local35 = camerapick(editorcamera, (Float mousex()), (Float mousey()))
                                    If (local35 = worldterrain) Then
                                        local62 = curbezier\Field0[curbezierpoint]
                                        local63 = curbezier\Field1[curbezierpoint]
                                        local64 = curbezier\Field2[curbezierpoint]
                                        local65 = pickedx()
                                        local66 = pickedy()
                                        local67 = pickedz()
                                        local24 = (First bezier)
                                        local56 = (local24\Field0[$00] - local65)
                                        local68 = (local24\Field1[$00] - local66)
                                        local57 = (local24\Field2[$00] - local67)
                                        local58 = sqr((((local56 * local56) + (local68 * local68)) + (local57 * local57)))
                                        If (((10.0 > local58) And (curbezier <> local24)) <> 0) Then
                                            local65 = local24\Field0[$00]
                                            local66 = local24\Field1[$00]
                                            local67 = local24\Field2[$00]
                                        EndIf
                                        local24 = (Last bezier)
                                        local56 = (local24\Field0[$01] - local65)
                                        local68 = (local24\Field1[$01] - local66)
                                        local57 = (local24\Field2[$01] - local67)
                                        local58 = sqr((((local56 * local56) + (local68 * local68)) + (local57 * local57)))
                                        If (((10.0 > local58) And (curbezier <> local24)) <> 0) Then
                                            local65 = local24\Field0[$01]
                                            local66 = local24\Field1[$01]
                                            local67 = local24\Field2[$01]
                                        EndIf
                                        beziermovepoint(curbezier, curbezierpoint, local65, local66, local67)
                                        bezierupdate(curbezier, curbezier)
                                        trackupdate()
                                        If (temptrackvar <> $00) Then
                                            curbezier\Field0[curbezierpoint] = local62
                                            curbezier\Field1[curbezierpoint] = local63
                                            curbezier\Field2[curbezierpoint] = local64
                                            bezierupdate(curbezier, curbezier)
                                            trackupdate()
                                        EndIf
                                    EndIf
                            End Select
                        EndIf
                        If (local59 > $00) Then
                            If (mousedown($01) = $00) Then
                                local59 = $00
                                For local24 = Each bezier
                                    For local22 = $00 To $03 Step $01
                                        entitypickmode(local24\Field3[local22], $02, $01)
                                    Next
                                Next
                                entitypickmode(track, $02, $01)
                                objectreposition()
                                powerupreposition()
                                local43 = $00
                                entitypickmode(track, $00, $01)
                                entitypickmode(worldterrain, $00, $01)
                            EndIf
                        EndIf
                    Case $04
                        If (mousedown($01) <> 0) Then
                            entitypickmode(track, $02, $01)
                            local69 = objectselect(editorcamera, mousex(), mousey())
                            If (local69 = Null) Then
                                local45 = camerapick(editorcamera, (Float mousex()), (Float mousey()))
                                If (((local45 <> $00) And (local45 <> track)) <> 0) Then
                                    local65 = pickedx()
                                    local66 = pickedy()
                                    local67 = pickedz()
                                    local70 = 10.0
                                    If (-10.0 < local66) Then
                                        If (objectcanplace(local65, local66, local67) = $01) Then
                                            curobject = objectnew(local12, local65, local66, local67, local70, $04)
                                        EndIf
                                    EndIf
                                EndIf
                            Else
                                curobject = local69
                            EndIf
                            entitypickmode(track, $00, $01)
                        EndIf
                        If (curobject <> Null) Then
                            If (keydown($D3) <> 0) Then
                                objectdelete(curobject, $01)
                                hideentity(objselectcube)
                                curobject = Null
                            EndIf
                        EndIf
                    Case $05
                        If (mousehit($01) <> 0) Then
                            entitypickmode(track, $02, $01)
                            local45 = camerapick(editorcamera, (Float mousex()), (Float mousey()))
                            If (local45 = track) Then
                                curpowerup = powerupselect(editorcamera, mousex(), mousey())
                                If (curpowerup = Null) Then
                                    curpowerup = powerupnew(local14, pickedx(), pickedy(), pickedz(), $01)
                                EndIf
                            EndIf
                            entitypickmode(track, $00, $01)
                        EndIf
                        If (curpowerup <> Null) Then
                            If (keydown($D3) <> 0) Then
                                powerupdelete(curpowerup)
                                hideentity(powerupselectcube)
                                curpowerup = Null
                            EndIf
                        EndIf
                End Select
            EndIf
        EndIf
        If (keyhit($01) > $00) Then
            alphamenuset("Quit")
        EndIf
        powerupupdate()
        renderworld(1.0)
        fadeupdate()
        flip($01)
    Until (fadecomplete = $02)
    editordelete()
    Return $00
End Function
