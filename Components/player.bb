Dialect "secure"

Type player
    Field Field0$
    Field Field1%
    Field Field2%
    Field Field3%
    Field Field4%
    Field Field5%
    Field Field6%
    Field Field7%
    Field Field8%[2]
    Field Field9%
    Field Field10%
    Field Field11%
    Field Field12%
    Field Field13#
    Field Field14#
    Field Field15#
    Field Field16#
    Field Field17#
    Field Field18#
    Field Field19#
    Field Field20#
    Field Field21#
    Field Field22#
    Field Field23#
    Field Field24#
    Field Field25#
    Field Field26%
    Field Field27%
    Field Field28%
    Field Field29%
    Field Field30%
    Field Field31%
    Field Field32.trackpiece
    Field Field33.trackpiece
    Field Field34.trackpiece
    Field Field35%
    Field Field36%
    Field Field37%
    Field Field38%
    Field Field39%
    Field Field40#
    Field Field41.emitter
    Field Field42%
    Field Field43%
    Field Field44%
    Field Field45%
    Field Field46%
    Field Field47.weapon
End Type

Dim playerheadtexture%($0A)
Dim playerbodytexture%($0A)
Dim playercharacterr%($0A)
Dim playercharacterg%($0A)
Dim playercharacterb%($0A)
Dim playertriketexture%($00)

Global playerdirtemitter.emittertype
Global playerentity%
Global playerlighttexture%
Global playerpivot%
Global playerwheeltexture%
Global updatepositiontimer%

Function playeraddcomputers%(arg0%)
    Local local0%
    Local local1%
    Local local2%
    Local local3%
    Local local4.player
    For local0 = $01 To arg0 Step $01
        Repeat
            local1 = $01
            local2 = rand($00, $0A)
            local3 = $00
            For local4 = Each player
                local3 = (local3 + $01)
                If (local4\Field1 = local2) Then
                    local1 = $00
                EndIf
            Next
            If (local3 > $0A) Then
                Return $00
            EndIf
        Until (local1 = $01)
        playernew("", local2, $00, $00, $00, $00)
    Next
    Return $00
End Function

Function playerclear%()
    Local local0%
    For local0 = $00 To $09 Step $01
        If (playerheadtexture(local0) <> $00) Then
            freetexture(playerheadtexture(local0))
            playerheadtexture(local0) = $00
        EndIf
        If (playerbodytexture(local0) <> $00) Then
            freetexture(playerbodytexture(local0))
            playerbodytexture(local0) = $00
        EndIf
    Next
    If (playerentity <> $00) Then
        freeentity(playerentity)
        playerentity = $00
    EndIf
    If (playerwheeltexture <> $00) Then
        freetexture(playerwheeltexture)
        playerwheeltexture = $00
    EndIf
    If (playerpivot <> $00) Then
        freeentity(playerpivot)
        playerpivot = $00
    EndIf
    If (playerlighttexture <> $00) Then
        freetexture(playerlighttexture)
        playerlighttexture = $00
    EndIf
    If (playerdirtemitter <> Null) Then
        emittertypedelete(playerdirtemitter)
        playerdirtemitter = Null
    EndIf
    Return $00
End Function

Function playerdelete%(arg0.player)
    freeentity(arg0\Field4)
    freeentity(arg0\Field11)
    freeentity(arg0\Field5)
    emitterdelete(arg0\Field41)
    Delete arg0
    Return $00
End Function

Function playerdeleteall%()
    Local local0.player
    For local0 = Each player
        playerdelete(local0)
    Next
    Return $00
End Function

Function playerfindkeyname$(arg0%)
    Return scancodename(arg0)
    Return ""
End Function

Function playerinit%()
    Local local0%
    Local local1#
    Local local2%
    Local local3#
    Local local4%
    Local local5%
    Local local6%
    Local local7%
    Local local8%
    playerclear()
    For local0 = $00 To $0A Step $01
        playerheadtexture(local0) = loadtexture((("Models\head" + (Str local0)) + ".png"), $09)
        playerbodytexture(local0) = loadtexture((("Models\body" + (Str local0)) + ".png"), $09)
    Next
    playerwheeltexture = loadtexture("Models\Wheel.png", $03)
    playertriketexture($00) = loadtexture((("Gfx\CyclePaint" + (Str worldskytype)) + ".bmp"), $41)
    playerentity = createpivot($00)
    local1 = -0.1
    local2 = loadanimmesh("Models\NewCharacter.b3d", playerentity)
    rotateentity(local2, 0.0, 180.0, 0.0, $00)
    positionentity(local2, 0.0, local1, 0.0, $00)
    local3 = 0.5
    local4 = loadmesh("Models\wheel.b3d", $00)
    scaleentity(local4, (0.85 * local3), (0.85 * local3), (0.85 * local3), $00)
    rotatemesh(local4, 0.0, 90.0, 0.0)
    positionentity(local4, (0.0 * local3), ((0.9 * local3) + local1), (2.0 * local3), $00)
    entityparent(local4, playerentity, $01)
    entitytexture(local4, playerwheeltexture, $00, $00)
    local4 = loadmesh("Models\wheel.b3d", $00)
    scalemesh(local4, (0.6 * local3), (0.6 * local3), (0.6 * local3))
    rotatemesh(local4, 0.0, 90.0, 0.0)
    positionentity(local4, (1.45 * local3), ((0.6 * local3) + local1), (-1.33 * local3), $00)
    entityparent(local4, playerentity, $01)
    entitytexture(local4, playerwheeltexture, $00, $00)
    local4 = loadmesh("Models\wheel.b3d", $00)
    scalemesh(local4, (0.6 * local3), (0.6 * local3), (0.6 * local3))
    rotatemesh(local4, 0.0, 90.0, 0.0)
    positionentity(local4, (-1.45 * local3), ((0.6 * local3) + local1), (-1.33 * local3), $00)
    entityparent(local4, playerentity, $01)
    entitytexture(local4, playerwheeltexture, $00, $00)
    local5 = loadmesh("Models\pedals.3ds", $00)
    scalemesh(local5, (1.6 * local3), (1.6 * local3), (1.6 * local3))
    rotatemesh(local5, 50.0, 0.0, 0.0)
    entitycolor(local5, 0.0, 0.0, 0.0)
    positionentity(local5, (0.0 * local3), ((0.9 * local3) + local1), (2.0 * local3), $00)
    scaleentity(local2, local3, local3, local3, $00)
    local6 = createsphere($08, $00)
    scaleentity(local6, (1.4 * local3), (1.5 * local3), (1.4 * local3), $00)
    rotateentity(local6, 0.0, 180.0, 0.0, $00)
    positionentity(local6, 0.0, ((5.0 * local3) + local1), 0.0, $00)
    entityparent(local6, playerentity, $01)
    local7 = loadsprite("Gfx\PlayerShadow.png", $33, $00)
    scalesprite(local7, 1.7, 1.7)
    spriteviewmode(local7, $02)
    positionentity(local7, 0.0, (0.1 + local1), 0.0, $00)
    rotateentity(local7, 90.0, 0.0, 0.0, $00)
    entityalpha(local7, 0.75)
    entityparent(local7, playerentity, $01)
    local8 = createsprite($00)
    scalesprite(local8, (5.0 * local3), (5.0 * local3))
    spriteviewmode(local8, $02)
    positionentity(local8, 0.0, (0.2 * local3), (7.0 * local3), $00)
    rotateentity(local8, 90.0, 0.0, 0.0, $00)
    playerlighttexture = loadtexture("Gfx\BikeLight.png", $01)
    entitytexture(local8, playerlighttexture, $00, $00)
    entityblend(local8, $03)
    entityparent(local8, playerentity, $01)
    hideentity(playerentity)
    playerpivot = createpivot($00)
    playerdirtemitter = emittertypenew($00, $01, 200.0, 300.0, $27, $1F, $17, $FFFFFFFE, $FFFFFFFF, $FFFFFFFF, 0.75, -0.025, 3.0, 3.0, 0.5, 0.0, 0.3, -0.01, 0.01, 0.0, 0.01, 0.02, 0.0)
    Restore player_colors
    For local0 = $00 To $0A Step $01
        Read playercharacterr(local0)
        Read playercharacterg(local0)
        Read playercharacterb(local0)
    Next
    Return $00
End Function

Function playernew.player(arg0$, arg1%, arg2%, arg3%, arg4%, arg5%)
    Local local0.player
    Local local1%
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    local0 = (New player)
    If (arg0 <> "") Then
        local0\Field0 = arg0
    Else
        local0\Field0 = playerrandomname("Gfx\Fnames")
    EndIf
    local0\Field1 = arg1
    local0\Field2 = arg5
    local0\Field26 = playercharacterr(local0\Field1)
    local0\Field27 = playercharacterg(local0\Field1)
    local0\Field28 = playercharacterb(local0\Field1)
    local0\Field4 = copyentity(playerentity, $00)
    local0\Field5 = createpivot($00)
    entitytype(local0\Field4, $02, $00)
    entityradius(local0\Field4, 0.2, 0.0)
    local0\Field6 = getchild(local0\Field4, $01)
    entitytexture(local0\Field6, playerbodytexture(local0\Field1), $00, $00)
    For local1 = $00 To $02 Step $01
        local0\Field8[local1] = getchild(local0\Field4, (local1 + $02))
    Next
    local0\Field9 = getchild(local0\Field4, $04)
    local0\Field10 = getchild(local0\Field4, $05)
    local0\Field11 = getchild(local0\Field4, $06)
    local0\Field12 = getchild(local0\Field4, $07)
    entityalpha(local0\Field12, worldcyclelightalpha(worldskytype))
    entityparent(local0\Field11, $00, $01)
    entitytexture(local0\Field10, playerheadtexture(local0\Field1), $00, $00)
    local0\Field7 = loadmesh((("Models\trike" + (Str local0\Field1)) + ".3ds"), $00)
    entitycolor(local0\Field7, (Float local0\Field26), (Float local0\Field27), (Float local0\Field28))
    local2 = 0.5
    rotatemesh(local0\Field7, 90.0, 0.0, 0.0)
    rotatemesh(local0\Field7, 0.0, 0.0, 180.0)
    scalemesh(local0\Field7, (1.6 * local2), (1.6 * local2), (1.6 * local2))
    entityparent(local0\Field7, local0\Field4, $01)
    local0\Field14 = local3
    local0\Field15 = local4
    local0\Field16 = local5
    positionentity(local0\Field4, local0\Field14, local0\Field15, local0\Field16, $00)
    If (mapentity <> $00) Then
        local0\Field31 = loadsprite("Gfx\MapPos.png", $03, mapentity)
        scalesprite(local0\Field31, 0.025, 0.025)
        entitycolor(local0\Field31, (Float arg2), (Float arg3), (Float arg4))
        entityalpha(local0\Field31, 1.0)
        entityfx(local0\Field31, $09)
    EndIf
    local0\Field41 = emitternew(playerdirtemitter, 0.0, 1.0, -2.0, $00, local0\Field4, 0.0, 0.0, 0.0)
    If (((local0\Field2 > $00) And $00) <> 0) Then
        If (((playercontrol((local0\Field2 - $01)) = $01) And (playercontrol(($01 - (local0\Field2 - $01))) = $00)) <> 0) Then
            For local1 = $00 To $03 Step $01
                If (joytype(local1) > $00) Then
                    local0\Field3 = (local1 + $01)
                EndIf
            Next
        EndIf
    EndIf
    Return local0
    Return Null
End Function

Function playerrandomname$(arg0$)
    Local local0%
    Local local1%
    Local local2$
    Local local3%
    Local local4$
    local0 = $00
    local1 = openfile(arg0)
    While (eof(local1) = $00)
        local2 = readline(local1)
        local0 = (local0 + $01)
    Wend
    closefile(local1)
    local3 = (Int rnd(1.0, (Float local0)))
    local0 = $00
    local1 = openfile(arg0)
    While (eof(local1) = $00)
        local2 = readline(local1)
        local0 = (local0 + $01)
        If (local0 = local3) Then
            local4 = local2
            Exit
        EndIf
    Wend
    closefile(local1)
    Return local4
    Return ""
End Function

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

Function playersort%()
    Local local0.player
    Local local1%
    Local local2.player
    Local local3.player
    local0 = (First player)
    If (local0 = Null) Then
        Return $00
    EndIf
    local1 = $01
    While (local1 <> 0)
        local1 = $00
        local2 = (Last player)
        While (local2 <> local0)
            local3 = (Before local2)
            If (local3 = Null) Then
                Exit
            EndIf
            If (((local2\Field35 * tracklength) + local2\Field36) > ((local3\Field35 * tracklength) + local3\Field36)) Then
                Insert local3 After local2
                local1 = $01
            Else
                local2 = local3
            EndIf
        Wend
        local0 = (After local2)
    Wend
    Return $00
End Function

Function playertrackposition%()
    Local local0%
    Local local1.bezier
    Local local2%
    Local local3#
    Local local4.player
    Local local5#
    Local local6#
    Local local7#
    Local local8#
    Local local9#
    Local local10#
    Local local11#
    Local local12#
    Local local13%
    local0 = createpivot($00)
    local1 = (First bezier)
    local2 = $00
    local3 = 0.15
    For local4 = Each player
        local5 = local3
        local6 = ((((((3.0 * local1\px[$02]) * ((1.0 - local5) ^ 2.0)) * local5) + (((1.0 - local5) ^ 3.0) * local1\px[$00])) + (((3.0 * local1\px[$03]) * (1.0 - local5)) * (local5 ^ 2.0))) + ((local5 ^ 3.0) * local1\px[$01]))
        local7 = ((((((3.0 * local1\pz[$02]) * ((1.0 - local5) ^ 2.0)) * local5) + (((1.0 - local5) ^ 3.0) * local1\pz[$00])) + (((3.0 * local1\pz[$03]) * (1.0 - local5)) * (local5 ^ 2.0))) + ((local5 ^ 3.0) * local1\pz[$01]))
        local5 = (local3 + 0.005)
        local8 = ((((((3.0 * local1\px[$02]) * ((1.0 - local5) ^ 2.0)) * local5) + (((1.0 - local5) ^ 3.0) * local1\px[$00])) + (((3.0 * local1\px[$03]) * (1.0 - local5)) * (local5 ^ 2.0))) + ((local5 ^ 3.0) * local1\px[$01]))
        local9 = ((((((3.0 * local1\pz[$02]) * ((1.0 - local5) ^ 2.0)) * local5) + (((1.0 - local5) ^ 3.0) * local1\pz[$00])) + (((3.0 * local1\pz[$03]) * (1.0 - local5)) * (local5 ^ 2.0))) + ((local5 ^ 3.0) * local1\pz[$01]))
        local10 = (local6 - local8)
        local11 = (local7 - local9)
        local12 = atan2(local10, (- local11))
        local13 = linepick(local6, 500.0, local7, 0.0, -600.0, 0.0, 0.0)
        positionentity(local0, pickedx(), (pickedy() + 8.0), pickedz(), $00)
        rotateentity(local0, 0.0, local12, 0.0, $00)
        Select local2
            Case $00
                tformpoint(((- trackwidth) / 4.0), 0.0, 0.0, local0, $00)
            Case $01
                tformpoint(0.0, 0.0, 0.0, local0, $00)
            Case $02
                tformpoint((trackwidth / 4.0), 0.0, 0.0, local0, $00)
        End Select
        rotateentity(local4\Field4, 0.0, local12, 0.0, $00)
        local4\Field14 = tformedx()
        local4\Field15 = tformedy()
        local4\Field16 = tformedz()
        entitytype(local4\Field4, $00, $00)
        positionentity(local4\Field4, local4\Field14, local4\Field15, local4\Field16, $01)
        entitytype(local4\Field4, $02, $00)
        local2 = (local2 + $01)
        If (local2 > $02) Then
            local2 = $00
            local3 = (local3 + 0.04)
        EndIf
        local4\Field35 = $01
    Next
    freeentity(local0)
    updateworld(1.0)
    Return $00
End Function

Function playerupdate%()
    Local local0.player
    Local local1%
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    Local local6#
    Local local7#
    Local local8#
    Local local9#
    Local local10%
    Local local11%
    Local local12.player
    Local local13#
    Local local14#
    Local local15#
    Local local16#
    Local local17%
    Local local18%
    Local local19#
    Local local20#
    Local local21.powerup
    Local local22%
    Local local23%
    Local local24#
    Local local25#
    Local local26#
    For local0 = Each player
        local0\Field21 = (local0\Field21 + -0.025)
        local0\Field20 = (local0\Field20 + local0\Field23)
        local0\Field21 = (local0\Field21 + local0\Field24)
        local0\Field22 = (local0\Field22 + local0\Field25)
        local0\Field14 = EntityX(local0\Field4, $00)
        local0\Field15 = EntityY(local0\Field4, $00)
        local0\Field16 = EntityZ(local0\Field4, $00)
        TranslateEntity(local0\Field4, local0\Field20, local0\Field21, local0\Field22, $00)
        local0\Field14 = EntityX(local0\Field4, $00)
        local0\Field15 = EntityY(local0\Field4, $00)
        local0\Field16 = EntityZ(local0\Field4, $00)
        If (EntityCollided(local0\Field4, $01) <> 0) Then
            For local1 = $01 To CountCollisions(local0\Field4) Step $01
                local2 = CollisionNX(local0\Field4, local1)
                local3 = CollisionNY(local0\Field4, local1)
                local4 = CollisionNZ(local0\Field4, local1)
                local5 = (((local0\Field20 * local2) + (local0\Field21 * local3)) + (local0\Field22 * local4))
                local6 = ((-2.0 * local2) * local5)
                local7 = ((-2.0 * local3) * local5)
                local8 = ((-2.0 * local4) * local5)
                local0\Field20 = ((local6 * 0.4) + local0\Field20)
                local0\Field21 = ((local7 * 0.4) + local0\Field21)
                local0\Field22 = ((local8 * 0.4) + local0\Field22)
            Next
            If (CollisionEntity(local0\Field4, $01) = track) Then
                local2 = CollisionNX(local0\Field4, $01)
                local3 = CollisionNY(local0\Field4, $01)
                local4 = CollisionNZ(local0\Field4, $01)
                AlignToVector(local0\Field4, local2, local3, local4, $02, 0.1)
                AlignToVector(local0\Field5, local2, local3, local4, $02, 1.0)
            EndIf
            local0\Field20 = (local0\Field20 * 0.98)
            local0\Field21 = (local0\Field21 * 0.98)
            local0\Field22 = (local0\Field22 * 0.98)
        EndIf
        local0\Field23 = 0.0
        local0\Field24 = 0.0
        local0\Field25 = 0.0
        local0\Field14 = EntityX(local0\Field4, $01)
        local0\Field15 = EntityY(local0\Field4, $01)
        local0\Field16 = EntityZ(local0\Field4, $01)
        local9 = Sqr((((local0\Field20 * local0\Field20) + (local0\Field21 * local0\Field21)) + (local0\Field22 * local0\Field22)))
        If (EntityCollided(local0\Field4, $01) <> 0) Then
            TurnEntity(local0\Field8[$00], (local9 * 35.0), 0.0, 0.0, $00)
            TurnEntity(local0\Field8[$01], (local9 * 47.0), 0.0, 0.0, $00)
            TurnEntity(local0\Field8[$02], (local9 * 47.0), 0.0, 0.0, $00)
            TurnEntity(local0\Field9, (local9 * 35.0), 0.0, 0.0, $00)
            local0\Field13 = ((local9 * 2.0) + local0\Field13)
            If (40.0 < local0\Field13) Then
                local0\Field13 = 0.0
            EndIf
            SetAnimTime(local0\Field6, local0\Field13, $00)
        EndIf
        local10 = LinePick(local0\Field14, local0\Field15, local0\Field16, 0.0, -10.0, 0.0, 0.0)
        If (local10 = track) Then
            PositionEntity(local0\Field11, PickedX(), (PickedY() + 0.15), PickedZ(), $00)
            AlignToVector(local0\Field11, (- PickedNX()), (- PickedNY()), (- PickedNZ()), $03, 1.0)
            RotateSprite(local0\Field11, (EntityYaw(local0\Field4, $01) + 180.0))
        Else
            PositionEntity(local0\Field11, -5.0, -5.0, -5.0, $00)
        EndIf
        If (EntityCollided(local0\Field4, $03) = trackwall) Then
            For local1 = $01 To CountCollisions(local0\Field4) Step $01
                If (CollisionEntity(local0\Field4, local1) = trackwall) Then
                    local2 = CollisionNX(local0\Field4, local1)
                    local3 = CollisionNY(local0\Field4, local1)
                    local4 = CollisionNZ(local0\Field4, local1)
                    local0\Field23 = ((local2 * 0.25) + local0\Field23)
                    local0\Field24 = ((local3 * 0.25) + local0\Field24)
                    local0\Field25 = ((local4 * 0.25) + local0\Field25)
                    Exit
                EndIf
            Next
        EndIf
        local11 = $00
        For local12 = Each player
            If (local12 <> local0) Then
                local13 = (local0\Field14 - local12\Field14)
                local14 = (local0\Field15 - local12\Field15)
                local15 = (local0\Field16 - local12\Field16)
                local16 = (((local13 * local13) + (local14 * local14)) + (local15 * local15))
                local17 = $01
                If (local0\Field47 <> Null) Then
                    If (local0\Field47\Field0 = $0E) Then
                        local17 = $00
                    EndIf
                EndIf
                local18 = $01
                If (local12\Field47 <> Null) Then
                    If (local12\Field47\Field0 = $0E) Then
                        local18 = $00
                    EndIf
                EndIf
                If (local17 = $01) Then
                    If ((((9.0 > local16) And (local18 = $01)) Or ((36.0 > local16) And (local18 = $00))) <> 0) Then
                        local19 = Sqr(local16)
                        If (local18 = $01) Then
                            local13 = ((local13 / local19) * 0.1)
                            local14 = ((local14 / local19) * 0.1)
                            local15 = ((local15 / local19) * 0.1)
                        Else
                            local13 = ((local13 / local19) * 0.3)
                            local14 = ((local14 / local19) * 0.3)
                            local15 = ((local15 / local19) * 0.3)
                        EndIf
                        local0\Field23 = (local0\Field23 + local13)
                        local0\Field24 = (local0\Field24 + local14)
                        local0\Field25 = (local0\Field25 + local15)
                    EndIf
                EndIf
                If (169.0 > local16) Then
                    AlignToVector(local0\Field10, local13, local14, local15, $03, 0.1)
                    RotateEntity(local0\Field10, EntityPitch(local0\Field10, $00), EntityYaw(local0\Field10, $00), 0.0, $00)
                    local20 = EntityYaw(local0\Field10, $00)
                    If (0.0 > local20) Then
                        local20 = (360.0 + local20)
                    EndIf
                    If (290.0 < local20) Then
                        RotateEntity(local0\Field10, EntityPitch(local0\Field10, $00), 290.0, 0.0, $00)
                    EndIf
                    If (70.0 > local20) Then
                        RotateEntity(local0\Field10, EntityPitch(local0\Field10, $00), 70.0, 0.0, $00)
                    EndIf
                    If (-20.0 > EntityPitch(local0\Field10, $00)) Then
                        RotateEntity(local0\Field10, -20.0, EntityYaw(local0\Field10, $00), 0.0, $00)
                    EndIf
                    If (20.0 < EntityPitch(local0\Field10, $00)) Then
                        RotateEntity(local0\Field10, 20.0, EntityYaw(local0\Field10, $00), 0.0, $00)
                    EndIf
                    local11 = $01
                EndIf
            EndIf
        Next
        If (local11 = $00) Then
            TFormVector(0.0, 0.0, -1.0, local0\Field4, $00)
            AlignToVector(local0\Field10, TFormedX(), TFormedY(), TFormedZ(), $03, 0.1)
            RotateEntity(local0\Field10, EntityPitch(local0\Field10, $00), EntityYaw(local0\Field10, $00), 0.0, $00)
        EndIf
        local0\Field32 = trackfind(local0\Field14, local0\Field15, local0\Field16)
        If (EntityCollided(local0\Field4, $01) = track) Then
            local0\Field41\Field8 = $00
            local0\Field34 = local0\Field32
        Else
            local0\Field41\Field8 = $01
        EndIf
        If (local0\Field32 <> Null) Then
            local0\Field36 = local0\Field32\Field8
            If (local0\Field32 <> local0\Field33) Then
                If (local0\Field33 <> Null) Then
                    If (((local0\Field33 = (Last trackpiece)) And (local0\Field32 = (First trackpiece))) <> 0) Then
                        local0\Field35 = (local0\Field35 + $01)
                        If (gamerace <> Null) Then
                            If (((local0\Field2 > $00) And (local0\Field35 <= gamerace\Field1)) <> 0) Then
                                If (menunumberplayers = $00) Then
                                    alphasettext("lap", ((("Lap " + (Str local0\Field35)) + "/") + (Str gamerace\Field1)), $FFFFFFFF)
                                Else
                                    alphasettext(("lap" + (Str local0\Field2)), ((("Lap " + (Str local0\Field35)) + "/") + (Str gamerace\Field1)), $FFFFFFFF)
                                EndIf
                            EndIf
                            If (local0\Field42 = $00) Then
                                If (local0\Field35 > gamerace\Field1) Then
                                    local0\Field42 = MilliSecs()
                                EndIf
                            EndIf
                        EndIf
                    EndIf
                    If (((local0\Field32 = (Last trackpiece)) And (local0\Field33 = (First trackpiece))) <> 0) Then
                        local0\Field35 = (local0\Field35 - $01)
                        If (local0\Field2 > $00) Then
                            If (local0\Field35 > $00) Then
                                If (gamerace <> Null) Then
                                    If (menunumberplayers = $00) Then
                                        alphasettext("lap", ((("Lap " + (Str local0\Field35)) + "/") + (Str gamerace\Field1)), $FFFFFFFF)
                                    Else
                                        alphasettext(("lap" + (Str local0\Field2)), ((("Lap " + (Str local0\Field35)) + "/") + (Str gamerace\Field1)), $FFFFFFFF)
                                    EndIf
                                EndIf
                            EndIf
                        EndIf
                    EndIf
                EndIf
            EndIf
            local0\Field33 = local0\Field32
        EndIf
        If (-1.0 > local0\Field15) Then
            If (local0\Field34 <> Null) Then
                If (local0\Field34 <> (Last trackpiece)) Then
                    local0\Field14 = local0\Field34\Field0
                    local0\Field15 = (local0\Field34\Field1 + 5.0)
                    local0\Field16 = local0\Field34\Field2
                    RotateEntity(local0\Field4, 0.0, local0\Field34\Field6, 0.0, $00)
                Else
                    local0\Field33 = (First trackpiece)
                    local0\Field34 = local0\Field33
                    local0\Field14 = local0\Field33\Field0
                    local0\Field15 = (local0\Field33\Field1 + 5.0)
                    local0\Field16 = local0\Field33\Field2
                    RotateEntity(local0\Field4, 0.0, local0\Field33\Field6, 0.0, $00)
                EndIf
                EntityType(local0\Field4, $00, $00)
                PositionEntity(local0\Field4, local0\Field14, local0\Field15, local0\Field16, $00)
                EntityType(local0\Field4, $02, $00)
                local0\Field20 = 0.0
                local0\Field21 = 0.0
                local0\Field22 = 0.0
                local0\Field23 = 0.0
                local0\Field24 = 0.0
                local0\Field25 = 0.0
                If (local0\Field2 = $01) Then
                    TFormPoint(0.0, 50.0, -70.0, local0\Field4, $00)
                    PositionEntity(gamecamera, TFormedX(), TFormedY(), TFormedZ(), $00)
                    TFormPoint(0.0, 50.0, -40.0, local0\Field4, $00)
                    PositionEntity(gamecamerapivot, TFormedX(), TFormedY(), TFormedZ(), $00)
                ElseIf (local0\Field2 = $02) Then
                    TFormPoint(0.0, 50.0, -70.0, local0\Field4, $00)
                    PositionEntity(gamecamera2, TFormedX(), TFormedY(), TFormedZ(), $00)
                    TFormPoint(0.0, 50.0, -40.0, local0\Field4, $00)
                    PositionEntity(gamecamerapivot2, TFormedX(), TFormedY(), TFormedZ(), $00)
                EndIf
            EndIf
        EndIf
        If (local0\Field29 < $01) Then
            local21 = powerupcollide(local0\Field14, local0\Field15, local0\Field16, 4.0)
            If (local21 <> Null) Then
                local0\Field30 = local21\Field4
                local0\Field29 = $01
                If (local0\Field2 > $00) Then
                    If (poweruptexturegui(local21\Field4) <> $00) Then
                        EntityTexture(gamepowerup((local0\Field2 - $01))\e[$00], poweruptexturegui(local21\Field4), $00, $00)
                    EndIf
                    ShowEntity(gamepowerup((local0\Field2 - $01))\e[$00])
                    If (menunumberplayers = $00) Then
                        alphasettext("powerupname0", powerupname(local21\Field4), $FFFFFFFF)
                    Else
                        alphasettext(("powerupname" + (Str local0\Field2)), powerupname(local21\Field4), $FFFFFFFF)
                    EndIf
                EndIf
                local0\Field37 = (Int (Rnd(4000.0, 0.0) + (Float MilliSecs())))
            EndIf
        EndIf
        If (gameevent >= $04) Then
            If (local0\Field2 > $00) Then
                If (local0\Field42 <= $00) Then
                    If (EntityCollided(local0\Field4, $01) <> 0) Then
                        RotateEntity(local0\Field5, EntityPitch(local0\Field5, $01), EntityYaw(local0\Field4, $01), EntityRoll(local0\Field5, $01), $00)
                        If (((KeyDown(playerkey((local0\Field2 - $01), $00)) And (playercontrol((local0\Field2 - $01)) = $00)) Or ((JoyYDir(local0\Field3) = $FFFFFFFF) And (playercontrol((local0\Field2 - $01)) = $01))) <> 0) Then
                            TFormVector(0.0, 0.0, 0.025, local0\Field5, $00)
                            local0\Field23 = (local0\Field23 + TFormedX())
                            local0\Field24 = (local0\Field24 + TFormedY())
                            local0\Field25 = (local0\Field25 + TFormedZ())
                        EndIf
                        If (((KeyDown(playerkey((local0\Field2 - $01), $02)) And (playercontrol((local0\Field2 - $01)) = $00)) Or ((JoyYDir(local0\Field3) = $01) And (playercontrol((local0\Field2 - $01)) = $01))) <> 0) Then
                            TFormVector(0.0, 0.0, -0.008, local0\Field5, $00)
                            local0\Field23 = (local0\Field23 + TFormedX())
                            local0\Field24 = (local0\Field24 + TFormedY())
                            local0\Field25 = (local0\Field25 + TFormedZ())
                        EndIf
                    EndIf
                    If (((KeyDown(playerkey((local0\Field2 - $01), ($03 - (local0\Field46 Shl $01)))) And (playercontrol((local0\Field2 - $01)) = $00)) Or ((JoyXDir(local0\Field3) = ((local0\Field46 Shl $01) + $FFFFFFFF)) And (playercontrol((local0\Field2 - $01)) = $01))) <> 0) Then
                        TurnEntity(local0\Field4, 0.0, 2.0, 0.0, $00)
                    EndIf
                    If (((KeyDown(playerkey((local0\Field2 - $01), ((local0\Field46 Shl $01) + $01))) And (playercontrol((local0\Field2 - $01)) = $00)) Or ((JoyXDir(local0\Field3) = ($01 - (local0\Field46 Shl $01))) And (playercontrol((local0\Field2 - $01)) = $01))) <> 0) Then
                        TurnEntity(local0\Field4, 0.0, -2.0, 0.0, $00)
                    EndIf
                    If (((KeyDown(playerkey((local0\Field2 - $01), $04)) And (playercontrol((local0\Field2 - $01)) = $00)) Or (JoyDown($01, local0\Field3) And (playercontrol((local0\Field2 - $01)) = $01))) <> 0) Then
                        If (local0\Field29 > $00) Then
                            powerupuse(local0)
                            HideEntity(gamepowerup((local0\Field2 - $01))\e[$00])
                            If (menunumberplayers = $00) Then
                                alphasettext("powerupname0", "", $FFFFFFFF)
                            Else
                                alphasettext(("powerupname" + (Str local0\Field2)), "", $FFFFFFFF)
                            EndIf
                        EndIf
                    EndIf
                EndIf
            Else
                If (local0\Field32 <> Null) Then
                    If (EntityCollided(local0\Field4, $03) <> 0) Then
                        local22 = ((Int Rnd(2.0, 0.0)) + $03)
                    Else
                        local22 = $03
                    EndIf
                    local23 = $00
                    Repeat
                        local0\Field32 = (After local0\Field32)
                        If (local0\Field32 = Null) Then
                            local0\Field32 = (First trackpiece)
                        EndIf
                        local23 = (local23 + $01)
                    Until (local23 > local22)
                    PositionEntity(playerpivot, local0\Field32\Field0, local0\Field32\Field1, local0\Field32\Field2, $00)
                    RotateEntity(playerpivot, 0.0, local0\Field32\Field6, 0.0, $00)
                    TFormPoint(0.0, 0.0, 0.0, playerpivot, $00)
                    If (-2.0 > local0\Field32\Field7) Then
                        local24 = ((- local0\Field32\Field7) / 13.0)
                        TFormPoint(((trackwidth * local24) * local9), 0.0, -6.0, playerpivot, $00)
                    ElseIf (2.0 < local0\Field32\Field7) Then
                        local24 = (local0\Field32\Field7 / 13.0)
                        TFormPoint((((- trackwidth) * local24) * local9), 0.0, -6.0, playerpivot, $00)
                    EndIf
                    local13 = (TFormedX() - local0\Field14)
                    local14 = (TFormedY() - local0\Field15)
                    local15 = (TFormedZ() - local0\Field16)
                    If (EntityCollided(local0\Field4, $01) <> 0) Then
                        local25 = EntityPitch(local0\Field4, $01)
                        local26 = EntityRoll(local0\Field4, $01)
                        AlignToVector(local0\Field4, local13, local14, local15, $03, 0.25)
                        RotateEntity(local0\Field4, local25, EntityYaw(local0\Field4, $01), local26, $01)
                        local25 = EntityPitch(local0\Field4, $01)
                        local26 = EntityRoll(local0\Field4, $01)
                        AlignToVector(local0\Field5, local13, local14, local15, $03, 1.0)
                        RotateEntity(local0\Field5, local25, EntityYaw(local0\Field5, $01), local26, $01)
                        TFormVector(0.0, 0.0, 0.026, local0\Field5, $00)
                        local0\Field23 = (local0\Field23 + TFormedX())
                        local0\Field24 = (local0\Field24 + TFormedY())
                        local0\Field25 = (local0\Field25 + TFormedZ())
                    EndIf
                EndIf
                If (MilliSecs() > local0\Field37) Then
                    powerupuse(local0)
                EndIf
            EndIf
            If (local0\Field31 <> $00) Then
                PositionEntity(local0\Field31, EntityX(local0\Field4, $01), 0.1, EntityZ(local0\Field4, $01), $00)
            EndIf
        EndIf
    Next
    If (gameevent = $04) Then
        If (MilliSecs() > updatepositiontimer) Then
            updatepositiontimer = (MilliSecs() + $1F4)
            playersort()
            local22 = $00
            For local0 = Each player
                local0\Field38 = local22
                If (local0\Field2 > $00) Then
                    lightupdate(EntityX(local0\Field4, $01), EntityY(local0\Field4, $01), EntityZ(local0\Field4, $01))
                    If (menunumberplayers = $00) Then
                        Select local0\Field38
                            Case $00
                                alphasettext("position", "1st", $FFFFFFFF)
                            Case $01
                                alphasettext("position", "2nd", $FFFFFFFF)
                            Case $02
                                alphasettext("position", "3rd", $FFFFFFFF)
                            Default
                                alphasettext("position", ((Str (local0\Field38 + $01)) + "th"), $FFFFFFFF)
                        End Select
                    Else
                        Select local0\Field38
                            Case $00
                                alphasettext(("position" + (Str local0\Field2)), "1st", $FFFFFFFF)
                            Case $01
                                alphasettext(("position" + (Str local0\Field2)), "2nd", $FFFFFFFF)
                            Case $02
                                alphasettext(("position" + (Str local0\Field2)), "3rd", $FFFFFFFF)
                            Default
                                alphasettext(("position" + (Str local0\Field2)), ((Str (local0\Field38 + $01)) + "th"), $FFFFFFFF)
                        End Select
                    EndIf
                EndIf
                local22 = (local22 + $01)
            Next
        EndIf
    EndIf
    Return $00
End Function

.player_colors
Data $FF, $00, $00
Data $FF, $FF, $00
Data $00, $C8, $00
Data $00, $00, $FF
Data $FF, $00, $FF
Data $00, $FF, $FF
Data $FF, $80, $00
Data $8C, $8C, $8C
Data $A2, $83, $40
Data $A6, $A3, $CF
Data $10, $10, $10
