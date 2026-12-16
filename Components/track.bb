Dialect "secure"

Type trackpiece
    Field Field0#
    Field Field1#
    Field Field2#
    Field Field3#
    Field Field4#
    Field Field5#
    Field Field6#
    Field Field7#
    Field Field8%
End Type

Dim tracklight%($09)
Dim tracklightpos#($09, $03)
Dim tracklighttexture%($09)

Global temptrackvar%
Global track%
Global trackbrush%
Global trackbrushwall%
Global trackcopy%
Global trackfinishflag%
Global trackfogcolorb%
Global trackfogcolorg%
Global trackfogcolorr%
Global trackfogintensity#
Global trackground%
Global trackheight#
Global tracklastangle#
Global tracklength%
Global tracklights%
Global tracklightsec%
Global tracklighttype%
Global tracksec#
Global tracksky%
Global tracktexture%
Global trackwall%
Global trackwallcopy%
Global trackwalltexture%
Global trackweather%
Global trackwidth#

Function trackclear%()
    Local local0%
    If (tracktexture <> $00) Then
        freebrush(tracktexture)
        tracktexture = $00
    EndIf
    If (trackwalltexture <> $00) Then
        freebrush(trackwalltexture)
        trackwalltexture = $00
    EndIf
    If (trackfinishflag <> $00) Then
        freebrush(trackfinishflag)
        trackfinishflag = $00
    EndIf
    For local0 = $00 To $03 Step $01
        If (tracklight(local0) <> $00) Then
            freeentity(tracklight(local0))
            tracklight(local0) = $00
        EndIf
        If (tracklighttexture(local0) <> $00) Then
            freetexture(tracklighttexture(local0))
            tracklighttexture(local0) = $00
        EndIf
    Next
    trackdelete()
    bezierdeleteall()
    Return $00
End Function

Function trackdelete%()
    Delete Each trackpiece
    If (track <> $00) Then
        freeentity(track)
        track = $00
    EndIf
    If (trackwall <> $00) Then
        freeentity(trackwall)
        trackwall = $00
    EndIf
    If (tracklights <> $00) Then
        freeentity(tracklights)
        tracklights = $00
    EndIf
    lightdeleteall()
    Return $00
End Function

Function trackfind.trackpiece(arg0#, arg1#, arg2#)
    Local local0.trackpiece
    Local local1#
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    Local local6.trackpiece
    local0 = (First trackpiece)
    local1 = (arg0 - local0\Field0)
    local2 = (arg1 - local0\Field1)
    local3 = (arg2 - local0\Field2)
    local4 = (((local1 * local1) + (local2 * local2)) + (local3 * local3))
    local5 = local4
    For local6 = Each trackpiece
        local1 = (arg0 - local6\Field0)
        local2 = (arg1 - local6\Field1)
        local3 = (arg2 - local6\Field2)
        local4 = (((local1 * local1) + (local2 * local2)) + (local3 * local3))
        If (local5 > local4) Then
            local5 = local4
            local0 = local6
        EndIf
    Next
    Return local0
    Return Null
End Function

Function trackinit%()
    Local local0%
    Local local1#
    Local local2%
    trackloadtextures()
    trackfinishflag = loadbrush("Gfx\finishflag0.png", $01, 1.0, 1.0)
    Restore light_positions
    For local0 = $00 To $03 Step $01
        tracklight(local0) = loadmesh((("Models\Light" + (Str local0)) + ".3ds"), $00)
        rotatemesh(tracklight(local0), -90.0, 90.0, 0.0)
        local1 = 3.0
        scalemesh(tracklight(local0), local1, local1, local1)
        tracklighttexture(local0) = loadtexture((("Gfx\lighttexture" + (Str local0)) + ".png"), $41)
        hideentity(tracklight(local0))
        For local2 = $00 To $03 Step $01
            Read tracklightpos(local0, local2)
            If (local2 < $03) Then
                tracklightpos(local0, local2) = (tracklightpos(local0, local2) * local1)
            EndIf
        Next
    Next
    Delete Each trackpiece
    Delete Each light
    Delete Each lightdirectx
    Return $00
End Function

Function trackload%(arg0$, arg1%)
    Local local0.bezier
    Local local1%
    Local local2$
    Local local3%
    Local local4%
    Local local5%
    Local local6%
    Local local7%
    Local local8%
    Local local9.obj
    Local local10.powerup
    Local local11.light
    trackdelete()
    For local0 = Each bezier
        bezierdelete(local0)
    Next
    objectdeleteall()
    powerupdeleteall()
    weapondeleteall()
    local1 = readfile(arg0)
    local2 = readline(local1)
    If (local2 <> "RacerTrack") Then
        closefile(local1)
        Return $00
    EndIf
    tracksky = (Int readline(local1))
    trackground = (Int readline(local1))
    trackweather = (Int readline(local1))
    trackfogcolorr = (Int readline(local1))
    trackfogcolorg = (Int readline(local1))
    trackfogcolorb = (Int readline(local1))
    trackfogintensity = (Float readline(local1))
    trackbrush = (Int readline(local1))
    trackbrushwall = (Int readline(local1))
    trackwidth = (Float readline(local1))
    trackheight = (Float readline(local1))
    tracksec = (Float readline(local1))
    tracklighttype = (Int readline(local1))
    tracklightsec = (Int readline(local1))
    local3 = (Int readline(local1))
    For local4 = $01 To local3 Step $01
        local0 = (New bezier)
        For local5 = $00 To $03 Step $01
            local0\px[local5] = (Float readline(local1))
            local0\pz[local5] = (Float readline(local1))
        Next
        If (arg1 = $01) Then
            bezieraddto(local0)
        EndIf
    Next
    For local0 = Each bezier
        local0\Field4 = bezierfindload((Int readline(local1)))
        local0\Field5 = bezierfindload((Int readline(local1)))
        local0\len = bezierlength(local0)
    Next
    For local6 = $00 To $FF Step $01
        For local7 = $00 To $FF Step $01
            worldheight(local6, local7) = (Float readline(local1))
        Next
    Next
    local8 = (Int readline(local1))
    For local4 = $01 To local8 Step $01
        local9 = (New obj)
        local9\Field0 = (Int readline(local1))
        local9\Field1 = (Float readline(local1))
        local9\Field2 = (Float readline(local1))
        local9\Field3 = (Float readline(local1))
        local9\Field4 = (Float readline(local1))
        local9\Field5 = (Float readline(local1))
        local9\Field6 = (Int readline(local1))
        objectaddto(local9, $01)
    Next
    local8 = (Int readline(local1))
    For local4 = $01 To local8 Step $01
        local10 = (New powerup)
        local10\Field4 = (Int readline(local1))
        local10\Field0 = (Float readline(local1))
        local10\Field1 = (Float readline(local1))
        local10\Field2 = (Float readline(local1))
        powerupaddto(local10)
    Next
    local8 = (Int readline(local1))
    For local4 = $01 To local8 Step $01
        local11 = (New light)
        local11\Field0 = (Float readline(local1))
        local11\Field1 = (Float readline(local1))
        local11\Field2 = (Float readline(local1))
        local11\Field3 = (Float readline(local1))
        local11\Field4 = (Int readline(local1))
        local11\Field5 = (Int readline(local1))
        local11\Field6 = (Int readline(local1))
        local11\Field7 = (Int readline(local1))
    Next
    closefile(local1)
    worldnew(tracksky, trackground, $01)
    objectupdate()
    For local6 = $00 To $FF Step $01
        For local7 = $00 To $FF Step $01
            modifyterrain(worldterrain, local6, local7, worldheight(local6, local7))
        Next
    Next
    For b.bezier = Each bezier
        For num = 0 To 3
            b\py[num] = ((terrainheight(worldterrain, (Int (b\px[num] / 4.0)), (Int (b\pz[num] / 4.0))) * 128.0) + -32.0)
        Next
    Next
    trackloadtextures()
    trackupdate()
    lightentity(track, $40, $40, $40)
    lightentity(trackwall, $40, $40, $40)
    entitypickmode(track, $02, $01)
    entitypickmode(trackwall, $02, $01)
    poweruprepositionshadow()
    Return $00
End Function

Function trackloadbezier%(arg0$)
    Local local0.bezier
    Local local1%
    Local local2$
    Local local3%
    Local local4%
    Local local5%
    For local0 = Each bezier
        bezierdelete(local0)
    Next
    local1 = readfile(arg0)
    local2 = readline(local1)
    If (local2 <> "RacerTrack") Then
        closefile(local1)
        Return $00
    EndIf
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    readline(local1)
    local3 = (Int readline(local1))
    For local4 = $01 To local3 Step $01
        local0 = (New bezier)
        For local5 = $00 To $03 Step $01
            local0\px[local5] = (Float readline(local1))
            local0\pz[local5] = (Float readline(local1))
        Next
    Next
    For local0 = Each bezier
        local0\Field4 = bezierfindload((Int readline(local1)))
        local0\Field5 = bezierfindload((Int readline(local1)))
        local0\len = bezierlength(local0)
    Next
    closefile(local1)
    Return $00
End Function

Function trackloadtextures%()
    If (tracktexture <> $00) Then
        freebrush(tracktexture)
        tracktexture = $00
    EndIf
    If (trackwalltexture <> $00) Then
        freebrush(trackwalltexture)
        trackwalltexture = $00
    EndIf
    tracktexture = loadbrush((("Gfx\track" + (Str trackbrush)) + ".png"), $09, 1.0, 1.0)
    trackwalltexture = loadbrush((("Gfx\wall" + (Str trackbrushwall)) + ".png"), $2D, 1.0, 1.0)
    Return $00
End Function

Function tracknew%(arg0%, arg1%, arg2#, arg3#, arg4#, arg5%, arg6%)
    Local local0%
    Local local1%
    Local local2%
    Local local3#
    Local local4#
    Local local5%
    Local local6%
    Local local7#
    Local local8%
    Local local9%
    Local local10.bezier
    Local local11#
    Local local12#
    Local local13#
    Local local14#
    Local local15#
    Local local16#
    Local local17#
    Local local18#
    Local local19#
    Local local20#
    Local local21#
    Local local22#
    Local local23#
    Local local24#
    Local local25#
    Local local26#
    Local local27%
    Local local28.trackpiece
    Local local29%
    Local local30#
    Local local31#
    Local local32#
    Local local33#
    Local local34#
    Local local35#
    Local local36#
    Local local37#
    Local local38#
    Local local39#
    Local local40#
    Local local41#
    Local local42#
    Local local43#
    Local local44#
    Local local45%
    Local local46#
    Local local47.bezier
    Local local48.bezier
    Local local49#
    Local local50%
    Local local51%
    Local local52#
    Local local53%
    Local local54%
    Local local55.trackpiece
    Delete Each trackpiece
    Delete Each light
    Delete Each lightdirectx
    tracklength = $00
    temptrackvar = $00
    trackdelete()
    trackbrush = arg0
    trackbrushwall = arg1
    trackwidth = arg2
    trackheight = arg3
    tracksec = arg4
    tracklighttype = arg5
    tracklightsec = arg6
    track = createmesh($00)
    local0 = createsurface(track, tracktexture)
    local1 = createsurface(track, tracktexture)
    trackwall = createmesh($00)
    local2 = createsurface(trackwall, trackwalltexture)
    If (tracklighttype > $FFFFFFFF) Then
        tracklights = createmesh($00)
        entitytexture(tracklights, tracklighttexture(tracklighttype), $00, $00)
    EndIf
    local3 = arg2
    local4 = (local3 / 2.0)
    local5 = $FFFFFFFD
    local6 = $FFFFFFFC
    local7 = -0.1
    local8 = createpivot($00)
    local9 = createpivot($00)
    local10 = (First bezier)
    local11 = -0.01
    local12 = ((((((3.0 * local10\px[$02]) * ((1.0 - local11) ^ 2.0)) * local11) + (((1.0 - local11) ^ 3.0) * local10\px[$00])) + (((3.0 * local10\px[$03]) * (1.0 - local11)) * (local11 ^ 2.0))) + ((local11 ^ 3.0) * local10\px[$01]))
    local13 = ((((((3.0 * local10\pz[$02]) * ((1.0 - local11) ^ 2.0)) * local11) + (((1.0 - local11) ^ 3.0) * local10\pz[$00])) + (((3.0 * local10\pz[$03]) * (1.0 - local11)) * (local11 ^ 2.0))) + ((local11 ^ 3.0) * local10\pz[$01]))
    bezheight# = ((((((3.0 * local10\py[$02]) * ((1.0 - local11) ^ 2.0)) * local11) + (((1.0 - local11) ^ 3.0) * local10\py[$00])) + (((3.0 * local10\py[$03]) * (1.0 - local11)) * (local11 ^ 2.0))) + ((local11 ^ 3.0) * local10\py[$01]))
    local14 = ((terrainheight(worldterrain, (Int (local12 / 4.0)), (Int (local13 / 4.0))) * 128.0) + -32.0)
    local15 = terrainy(worldterrain, local12, local14, local13)
    For local10 = Each bezier
        local11 = 0.0
        Repeat
            local16 = ((((((3.0 * local10\px[$02]) * ((1.0 - local11) ^ 2.0)) * local11) + (((1.0 - local11) ^ 3.0) * local10\px[$00])) + (((3.0 * local10\px[$03]) * (1.0 - local11)) * (local11 ^ 2.0))) + ((local11 ^ 3.0) * local10\px[$01]))
            local17 = ((((((3.0 * local10\pz[$02]) * ((1.0 - local11) ^ 2.0)) * local11) + (((1.0 - local11) ^ 3.0) * local10\pz[$00])) + (((3.0 * local10\pz[$03]) * (1.0 - local11)) * (local11 ^ 2.0))) + ((local11 ^ 3.0) * local10\pz[$01]))
            bezheight# = ((((((3.0 * local10\py[$02]) * ((1.0 - local11) ^ 2.0)) * local11) + (((1.0 - local11) ^ 3.0) * local10\py[$00])) + (((3.0 * local10\py[$03]) * (1.0 - local11)) * (local11 ^ 2.0))) + ((local11 ^ 3.0) * local10\py[$01]))
            local14 = ((terrainheight(worldterrain, (Int (local16 / 4.0)), (Int (local17 / 4.0))) * 128.0) + -32.0)
            local18 = terrainy(worldterrain, local16, local14, local17)
            local19 = (local12 - local16)
            local20 = (local15 - local18)
            local21 = (local13 - local17)
            local22 = sqr((((local19 * local19) + (local20 * local20)) + (local21 * local21)))
            If (arg4 < local22) Then
                local22 = sqr(((local19 * local19) + (local21 * local21)))
                local23 = atan2(local20, local22)
                tracklastangle = atan2(local19, (- local21))
                rotateentity(local8, local23, tracklastangle, 0.0, $00)
                local24 = local18
                positionentity(local8, local16, local24, local17, $00)
                local25 = (- local4)
                Repeat
                    tformpoint(local25, 0.0, 0.0, local8, $00)
                    local14 = ((terrainheight(worldterrain, (Int (tformedx() / 4.0)), (Int (tformedz() / 4.0))) * 128.0) + -32.0)
                    local26 = terrainy(worldterrain, tformedx(), local14, tformedz())
                    If (local24 < local26) Then
                        local24 = local26
                    EndIf
                    local25 = ((local4 / 4.0) + local25)
                Until (local25 >= ((local4 / 4.0) + local4))
                If (0.0 > local24) Then
                    local24 = 0.0
                EndIf
                positionentity(local8, local16, local24, local17)
                ;positionentity(local8, local16, bezheight, local17)
                If (local27 = $00) Then
                    local7 = (local7 + 0.1)
                    If (0.9 < local7) Then
                        local7 = 1.0
                        local27 = $01
                    EndIf
                Else
                    local7 = (local7 - 0.1)
                    If (0.1 > local7) Then
                        local7 = 0.0
                        local27 = $00
                    EndIf
                EndIf
                tformpoint((- local4), 1.0, 0.0, local8, $00)
                addvertex(local0, tformedx(), tformedy(), tformedz(), 0.0, local7, 1.0)
                addvertex(local1, tformedx(), tformedy(), tformedz(), 0.0, local7, 1.0)
                tformpoint(0.0, 1.0, 0.0, local8, $00)
                addvertex(local0, tformedx(), tformedy(), tformedz(), 0.5, local7, 1.0)
                addvertex(local1, tformedx(), tformedy(), tformedz(), 0.5, local7, 1.0)
                tformpoint(local4, 1.0, 0.0, local8, $00)
                addvertex(local0, tformedx(), tformedy(), tformedz(), 1.0, local7, 1.0)
                addvertex(local1, tformedx(), tformedy(), tformedz(), 1.0, local7, 1.0)
                If (local5 > $FFFFFFFD) Then
                    addtriangle(local0, (local5 + $03), (local5 + $01), local5)
                    addtriangle(local0, (local5 + $03), (local5 + $04), (local5 + $01))
                    addtriangle(local0, (local5 + $04), (local5 + $02), (local5 + $01))
                    addtriangle(local0, (local5 + $04), (local5 + $05), (local5 + $02))
                    local28 = (New trackpiece)
                    local28\Field0 = ((((vertexx(local0, local5) + vertexx(local0, (local5 + $02))) + vertexx(local0, (local5 + $03))) + vertexx(local0, (local5 + $05))) / 4.0)
                    local28\Field1 = ((((vertexy(local0, local5) + vertexy(local0, (local5 + $02))) + vertexy(local0, (local5 + $03))) + vertexy(local0, (local5 + $05))) / 4.0)
                    local28\Field2 = ((((vertexz(local0, local5) + vertexz(local0, (local5 + $02))) + vertexz(local0, (local5 + $03))) + vertexz(local0, (local5 + $05))) / 4.0)
                    tracklength = (tracklength + $01)
                    local28\Field8 = tracklength
                    local28\Field6 = tracklastangle
                    If (tracklighttype > $FFFFFFFF) Then
                        If (local29 >= tracklightsec) Then
                            local30 = (vertexx(local0, (local5 + $03)) - vertexx(local0, local5))
                            local31 = (vertexy(local0, (local5 + $03)) - vertexy(local0, local5))
                            local32 = (vertexz(local0, (local5 + $03)) - vertexz(local0, local5))
                            local33 = (vertexx(local0, (local5 + $01)) - vertexx(local0, local5))
                            local34 = (vertexy(local0, (local5 + $01)) - vertexy(local0, local5))
                            local35 = (vertexz(local0, (local5 + $01)) - vertexz(local0, local5))
                            local36 = ((local31 * local35) - (local34 * local32))
                            local37 = ((local32 * local33) - (local35 * local30))
                            local38 = ((local30 * local34) - (local33 * local31))
                            aligntovector(local9, local36, local37, local38, $02, 1.0)
                            local39 = entitypitch(local9, $00)
                            local40 = entityyaw(local9, $00)
                            local41 = entityroll(local9, $00)
                            local19 = ((vertexx(local0, local5) + vertexx(local0, (local5 + $03))) / 2.0)
                            local20 = ((vertexy(local0, local5) + vertexy(local0, (local5 + $03))) / 2.0)
                            local21 = ((vertexz(local0, local5) + vertexz(local0, (local5 + $03))) / 2.0)
                            positionentity(local9, local19, local20, local21, $00)
                            rotateentity(local9, local39, local40, local41, $00)
                            turnentity(local9, 0.0, (tracklastangle - 90.0), 0.0, $00)
                            tformpoint(tracklightpos(tracklighttype, $00), tracklightpos(tracklighttype, $01), tracklightpos(tracklighttype, $02), local9, $00)
                            local42 = tformedx()
                            local43 = tformedy()
                            local44 = tformedz()
                            lightnew(local42, local43, local44, tracklightpos(tracklighttype, $03), $FF, $FF, $FF)
                            rotateentity(local9, 0.0, 0.0, 0.0, $00)
                            local45 = copymesh(tracklight(tracklighttype), $00)
                            rotatemesh(local45, 0.0, (tracklastangle - 90.0), 0.0)
                            rotatemesh(local45, local39, local40, local41)
                            positionmesh(local45, local19, local20, local21)
                            addmesh(local45, tracklights)
                            freeentity(local45)
                            local19 = ((vertexx(local0, (local5 + $02)) + vertexx(local0, (local5 + $05))) / 2.0)
                            local20 = ((vertexy(local0, (local5 + $02)) + vertexy(local0, (local5 + $05))) / 2.0)
                            local21 = ((vertexz(local0, (local5 + $02)) + vertexz(local0, (local5 + $05))) / 2.0)
                            positionentity(local9, local19, local20, local21, $00)
                            rotateentity(local9, local39, local40, local41, $00)
                            turnentity(local9, 0.0, (tracklastangle + 90.0), 0.0, $00)
                            tformpoint(tracklightpos(tracklighttype, $00), tracklightpos(tracklighttype, $01), tracklightpos(tracklighttype, $02), local9, $00)
                            lightnew(tformedx(), tformedy(), tformedz(), tracklightpos(tracklighttype, $03), $FF, $FF, $FF)
                            local42 = (local42 + tformedx())
                            local43 = (local43 + tformedy())
                            local44 = (local44 + tformedz())
                            lightdirectxnew((local42 / 2.0), (local43 / 2.0), (local44 / 2.0), (tracklightpos(tracklighttype, $03) / 2.0), $FF, $FF, $FF)
                            rotateentity(local9, 0.0, 0.0, 0.0, $00)
                            local45 = copymesh(tracklight(tracklighttype), $00)
                            rotatemesh(local45, 0.0, (tracklastangle + 90.0), 0.0)
                            rotatemesh(local45, local39, local40, local41)
                            positionmesh(local45, local19, local20, local21)
                            addmesh(local45, tracklights)
                            freeentity(local45)
                            local29 = $00
                        EndIf
                        local29 = (local29 + $01)
                    EndIf
                EndIf
                local46 = (2.0 - local46)
                tformpoint((- local4), 1.0, 0.0, local8, $00)
                addvertex(local2, tformedx(), tformedy(), tformedz(), local46, 1.0, 1.0)
                tformpoint((- local4), (1.0 + arg3), 0.0, local8, $00)
                addvertex(local2, tformedx(), tformedy(), tformedz(), local46, 0.0, 1.0)
                tformpoint(local4, 1.0, 0.0, local8, $00)
                addvertex(local2, tformedx(), tformedy(), tformedz(), local46, 1.0, 1.0)
                tformpoint(local4, (1.0 + arg3), 0.0, local8, $00)
                addvertex(local2, tformedx(), tformedy(), tformedz(), local46, 0.0, 1.0)
                If (local6 > $FFFFFFFC) Then
                    addtriangle(local2, (local6 + $05), (local6 + $04), local6)
                    addtriangle(local2, (local6 + $01), (local6 + $05), local6)
                    addtriangle(local2, (local6 + $02), (local6 + $06), (local6 + $07))
                    addtriangle(local2, (local6 + $02), (local6 + $07), (local6 + $03))
                EndIf
                local12 = local16
                local15 = local18
                local13 = local17
                local5 = (local5 + $03)
                local6 = (local6 + $04)
            EndIf
            local11 = (local11 + 0.01)
        Until (1.0 <= local11)
    Next
    local47 = (First bezier)
    local48 = (Last bezier)
    local19 = (local47\px[$00] - local48\px[$01])
    local20 = (local47\py[$00] - local48\py[$01])
    local21 = (local47\pz[$00] - local48\pz[$01])
    local22 = sqr((((local19 * local19) + (local20 * local20)) + (local21 * local21)))
    If (10.0 > local22) Then
        addtriangle(local0, $00, ((local5 + $01) - $03), (local5 - $03))
        addtriangle(local0, $00, $01, ((local5 + $01) - $03))
        addtriangle(local0, $01, ((local5 + $02) - $03), ((local5 + $01) - $03))
        addtriangle(local0, $01, $02, ((local5 + $02) - $03))
        local6 = (countvertices(local2) - $01)
        addtriangle(local2, $01, $00, (local6 - $03))
        addtriangle(local2, (local6 - $02), $01, (local6 - $03))
        addtriangle(local2, (local6 - $01), $02, $03)
        addtriangle(local2, (local6 - $01), $03, local6)
    EndIf
    freeentity(local8)
    freeentity(local9)
    updatenormals(track)
    updatenormals(trackwall)
    If (tracklighttype > $FFFFFFFF) Then
        updatenormals(tracklights)
    EndIf
    trackcopy = copymesh(track, track)
    flipmesh(trackcopy)
    trackwallcopy = copymesh(trackwall, trackwall)
    flipmesh(trackwallcopy)
    entitytype(track, $01, $00)
    entitytype(trackwall, $03, $00)
    local49 = 14.0
    local50 = createcylinder($03, $01, $00)
    positionmesh(local50, 0.0, 1.0, 0.0)
    scalemesh(local50, 0.1, (local49 / 2.0), 0.1)
    positionentity(local50, vertexx(local0, $00), vertexy(local0, $00), vertexz(local0, $00), $00)
    aligntovector(local50, vertexnx(local0, $00), vertexny(local0, $00), vertexnz(local0, $00), $02, 1.0)
    entityparent(local50, track, $01)
    local51 = createcylinder($03, $01, $00)
    positionmesh(local51, 0.0, 1.0, 0.0)
    scalemesh(local51, 0.1, (local49 / 2.0), 0.1)
    positionentity(local51, vertexx(local0, $02), vertexy(local0, $02), vertexz(local0, $02), $00)
    aligntovector(local51, vertexnx(local0, $02), vertexny(local0, $02), vertexnz(local0, $02), $02, 1.0)
    entityparent(local51, track, $01)
    local52 = 3.0
    local53 = createmesh($00)
    local0 = createsurface(local53, trackfinishflag)
    tformpoint(0.0, (local49 - local52), 0.0, local50, $00)
    local54 = addvertex(local0, tformedx(), tformedy(), tformedz(), 0.0, 1.0, 1.0)
    tformpoint(0.0, local49, 0.0, local50, $00)
    addvertex(local0, tformedx(), tformedy(), tformedz(), 0.0, 0.0, 1.0)
    tformpoint(0.0, (local49 - local52), 0.0, local51, $00)
    addvertex(local0, tformedx(), tformedy(), tformedz(), 6.0, 1.0, 1.0)
    tformpoint(0.0, local49, 0.0, local51, $00)
    addvertex(local0, tformedx(), tformedy(), tformedz(), 6.0, 0.0, 1.0)
    addtriangle(local0, local54, (local54 + $01), (local54 + $02))
    addtriangle(local0, (local54 + $01), (local54 + $03), (local54 + $02))
    addtriangle(local0, (local54 + $02), (local54 + $01), local54)
    addtriangle(local0, (local54 + $02), (local54 + $03), (local54 + $01))
    entityparent(local53, track, $01)
    updatenormals(local53)
    For local28 = Each trackpiece
        local55 = (After local28)
        If (local55 = Null) Then
            local55 = (First trackpiece)
        EndIf
        local28\Field7 = (local55\Field6 - local28\Field6)
    Next
    If (tracklighttype > $FFFFFFFF) Then
        entityfx(track, $03)
        entityfx(trackwall, $07)
        entityfx(tracklights, $03)
        lightentity(track, $40, $40, $40)
        lightentity(trackwall, $40, $40, $40)
        lightentity(tracklights, $40, $40, $40)
    EndIf
    Return $00
End Function

Function trackresetnew%()
    Local local0.bezier
    Local local1%
    trackdelete()
    For local0 = Each bezier
        bezierdelete(local0)
    Next
    tracksky = $00
    trackground = $00
    trackweather = $00
    trackfogcolorr = $00
    trackfogcolorg = $00
    trackfogcolorb = $00
    trackfogintensity = 0.0
    trackloadtextures()
    worldnew(tracksky, trackground, $00)
    objectdeleteall()
    powerupdeleteall()
    weapondeleteall()
    trackdelete()
    curbezier = beziernew(472.0, 512.0, 492.0, 512.0, 552.0, 512.0, 532.0, 512.0)
    For local1 = $00 To $03 Step $01
        hideentity(curbezier\h[local1])
    Next
    For local1 = 0 To 1
        hideentity(curbezier\hl[local1])
    Next
    tracknew($00, $00, 30.0, 2.5, 4.0, $FFFFFFFF, $0A)
    objectupdate()
    trackupdate()
    lightentity(track, $40, $40, $40)
    lightentity(trackwall, $40, $40, $40)
    Return $00
End Function

Function tracksave%(arg0$)
    Local local0%
    Local local1%
    Local local2.bezier
    Local local3%
    Local local4%
    Local local5.obj
    Local local6.powerup
    Local local7.light
    local0 = writefile(arg0)
    writeline(local0, "RacerTrack")
    writeline(local0, (Str tracksky))
    writeline(local0, (Str trackground))
    writeline(local0, (Str trackweather))
    writeline(local0, (Str trackfogcolorr))
    writeline(local0, (Str trackfogcolorg))
    writeline(local0, (Str trackfogcolorb))
    writeline(local0, (Str trackfogintensity))
    writeline(local0, (Str trackbrush))
    writeline(local0, (Str trackbrushwall))
    writeline(local0, (Str trackwidth))
    writeline(local0, (Str trackheight))
    writeline(local0, (Str tracksec))
    writeline(local0, (Str tracklighttype))
    writeline(local0, (Str tracklightsec))
    local1 = $00
    For local2 = Each bezier
        local1 = (local1 + $01)
    Next
    writeline(local0, (Str local1))
    For local2 = Each bezier
        For local1 = $00 To $03 Step $01
            writeline(local0, (Str local2\px[local1]))
            writeline(local0, (Str local2\pz[local1]))
        Next
    Next
    For local2 = Each bezier
        writeline(local0, (Str bezierfindsave(local2\Field4)))
        writeline(local0, (Str bezierfindsave(local2\Field5)))
    Next
    For local3 = $00 To $FF Step $01
        For local4 = $00 To $FF Step $01
            writeline(local0, (Str worldheight(local3, local4)))
        Next
    Next
    local1 = $00
    For local5 = Each obj
        local1 = (local1 + $01)
    Next
    writeline(local0, (Str local1))
    For local5 = Each obj
        writeline(local0, (Str local5\Field0))
        writeline(local0, (Str local5\Field1))
        writeline(local0, (Str local5\Field2))
        writeline(local0, (Str local5\Field3))
        writeline(local0, (Str local5\Field4))
        writeline(local0, (Str local5\Field5))
        writeline(local0, (Str local5\Field6))
    Next
    local1 = $00
    For local6 = Each powerup
        local1 = (local1 + $01)
    Next
    writeline(local0, (Str local1))
    For local6 = Each powerup
        writeline(local0, (Str local6\Field4))
        writeline(local0, (Str local6\Field0))
        writeline(local0, (Str local6\Field1))
        writeline(local0, (Str local6\Field2))
    Next
    local1 = $00
    For local7 = Each light
        local1 = (local1 + $01)
    Next
    writeline(local0, (Str local1))
    For local7 = Each light
        writeline(local0, (Str local7\Field0))
        writeline(local0, (Str local7\Field1))
        writeline(local0, (Str local7\Field2))
        writeline(local0, (Str local7\Field3))
        writeline(local0, (Str local7\Field4))
        writeline(local0, (Str local7\Field5))
        writeline(local0, (Str local7\Field6))
        writeline(local0, (Str local7\Field7))
    Next
    closefile(local0)
    Return $00
End Function

Function trackupdate%()
    Local local0.bezier
    Local local1%
    Local local2%
    trackdelete()
    tracknew(trackbrush, trackbrushwall, trackwidth, trackheight, tracksec, tracklighttype, tracklightsec)
    EntityPickMode(track, 0) ; why??
    EntityPickMode(worldterrain, 2)

    ; hide bezier handles from picking (required or else the handles float upwards)
    For local0 = Each bezier
        For local1 = 0 To 3
            If (local0\h[local1] <> 0) Then HideEntity(local0\h[local1])
        Next
    Next

    ; actually update track
    For local0 = Each bezier
        For local1 = 0 To 3
            If (local0\h[local1] <> 0) Then
                local2 = LinePick(local0\px[local1], 400, local0\pz[local1], 0, -600, 0)
                If (local2 <> 0) Then
                    local0\py[local1] = PickedY()
                    bezierupdate(local0, local0)
                EndIf
            EndIf
        Next
    Next

    ; show handles again
    For local0 = Each bezier
        For local1 = 0 To 3
            If (local0\h[local1] <> 0) Then ShowEntity(local0\h[local1])
        Next
    Next
    EntityPickMode(track, 0)
    Return $00
End Function

.light_positions
Data $00, $03, 1.1, $19
Data $00, 2.4, $00, $19
Data $00, 2.3, 0.2, $19
Data $00, 1.5, $00, $19