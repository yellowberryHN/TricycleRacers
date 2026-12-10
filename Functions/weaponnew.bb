Function weaponnew.weapon(arg0%, arg1.player)
    Local local0.weapon
    Local local2%
    Local local3.weapon
    Local local4%
    local0 = (New weapon)
    local0\Field0 = arg0
    local0\Field11 = arg1
    local0\Field11\Field47 = local0
    local0\Field1 = arg1\Field14
    local0\Field2 = arg1\Field15
    local0\Field3 = arg1\Field16
    If (weaponentity(local0\Field0) <> $00) Then
        local0\Field7 = copyentity(weaponentity(local0\Field0), $00)
        rotateentity(local0\Field7, entitypitch(arg1\Field4, $01), entityyaw(arg1\Field4, $01), entityroll(arg1\Field4, $01), $00)
        positionentity(local0\Field7, local0\Field1, local0\Field2, local0\Field3, $00)
    EndIf
    local0\Field8 = millisecs()
    Select local0\Field0
        Case $00
            local0\Field9 = emitternew(weaponemittertype($00), local0\Field1, local0\Field2, local0\Field3, $00, local0\Field7, 0.0, 0.0, -2.0)
        Case $01
            local0\Field9 = emitternew(weaponemittertype($00), local0\Field1, local0\Field2, local0\Field3, $00, local0\Field7, -0.5, 0.0, -2.0)
            local0\Field10 = emitternew(weaponemittertype($00), local0\Field1, local0\Field2, local0\Field3, $00, local0\Field7, 0.5, 0.0, -2.0)
        Case $02
            local0\Field2 = (local0\Field2 + 2.0)
            local0\Field9 = emitternew(weaponemittertype($00), local0\Field1, local0\Field2, local0\Field3, $00, local0\Field7, 0.0, 0.0, 0.0)
            If (gamesound($00) <> $00) Then
                ChannelVolume(emitsound(gamesound($00), local0\Field7), gamevolume)
            EndIf
        Case $03
            turnentity(arg1\Field4, 0.0, -3.0, 0.0, $00)
            weaponnew($02, arg1)
            turnentity(arg1\Field4, 0.0, 6.0, 0.0, $00)
            weaponnew($02, arg1)
            turnentity(arg1\Field4, 0.0, -3.0, 0.0, $00)
            weapondelete(local0)
        Case $04
            local2 = linepick(local0\Field1, local0\Field2, local0\Field3, 0.0, (- local0\Field2), 0.0, 0.0)
            If (local2 <> $00) Then
                local0\Field1 = pickedx()
                local0\Field2 = (pickedy() + 0.1)
                local0\Field3 = pickedz()
                aligntovector(local0\Field7, (- pickednx()), (- pickedny()), (- pickednz()), $03, 1.0)
            EndIf
        Case $05
            local2 = linepick(local0\Field1, local0\Field2, local0\Field3, 0.0, (- local0\Field2), 0.0, 0.0)
            If (local2 <> $00) Then
                local0\Field1 = pickedx()
                local0\Field2 = (pickedy() + 0.1)
                local0\Field3 = pickedz()
                aligntovector(local0\Field7, (- pickednx()), (- pickedny()), (- pickednz()), $03, 1.0)
            EndIf
            local0\Field9 = emitternew(weaponemittertype($02), local0\Field1, local0\Field2, local0\Field3, $00, $00, 0.0, 0.0, 0.0)
            If (gamesound($01) <> $00) Then
                ChannelVolume(emitsound(gamesound($01), local0\Field7), gamevolume)
            EndIf
        Case $06
            If (gamesound($03) <> $00) Then
                ChannelVolume(emitsound(gamesound($03), local0\Field7), gamevolume)
            EndIf
        Case $07
            local0\Field11\Field39 = $01
            rotateentity(local0\Field7, entityroll(local0\Field11\Field4, $01), entityyaw(local0\Field11\Field4, $01), entitypitch(local0\Field11\Field4, $01), $01)
            tformpoint(0.0, 1.5, -0.2, local0\Field11\Field4, $00)
            positionentity(local0\Field7, tformedx(), tformedy(), tformedz(), $01)
            For local3 = Each weapon
                If (local3\Field11 = local0\Field11) Then
                    If (local3\Field0 = $07) Then
                        If (local3 <> local0) Then
                            weapondelete(local3)
                        EndIf
                    EndIf
                EndIf
            Next
        Case $08
            If (gamesound($03) <> $00) Then
                emitsound(gamesound($03), local0\Field7)
            EndIf
            local0\Field12 = 2.0
            setanimtime(getchild(local0\Field7, $01), local0\Field12, $00)
            entityradius(local0\Field7, 1.0, 0.0)
            positionentity(local0\Field7, local0\Field1, (local0\Field2 + 2.0), local0\Field3, $00)
            entitytype(local0\Field7, $02, $00)
        Case $09
            local2 = linepick(local0\Field1, local0\Field2, local0\Field3, 0.0, (- local0\Field2), 0.0, 0.0)
            If (local2 <> $00) Then
                local0\Field1 = pickedx()
                local0\Field2 = (pickedy() + 0.1)
                local0\Field3 = pickedz()
                aligntovector(local0\Field7, (- pickednx()), (- pickedny()), (- pickednz()), $03, 1.0)
            EndIf
        Case $0A
            local2 = linepick(local0\Field1, local0\Field2, local0\Field3, 0.0, (- local0\Field2), 0.0, 0.0)
            If (local2 <> $00) Then
                local0\Field1 = pickedx()
                local0\Field2 = (pickedy() + 0.1)
                local0\Field3 = pickedz()
                aligntovector(local0\Field7, (- pickednx()), (- pickedny()), (- pickednz()), $03, 1.0)
            EndIf
        Case $0B,$0C
            For local3 = Each weapon
                If (local3\Field11 = local0\Field11) Then
                    If (((local3\Field0 = $0B) Or (local3\Field0 = $0C)) <> 0) Then
                        If (local3 <> local0) Then
                            weapondelete(local3)
                        EndIf
                    EndIf
                EndIf
            Next
        Case $0D
            For local3 = Each weapon
                If (local3\Field11 = local0\Field11) Then
                    If (local3\Field0 = $0D) Then
                        If (local3 <> local0) Then
                            weapondelete(local3)
                        EndIf
                    EndIf
                EndIf
            Next
            local0\Field11\Field47 = local0
            local0\Field11\Field46 = $01
            If (local0\Field11\Field2 > $00) Then
                If (local0\Field11\Field2 = $01) Then
                    local0\Field13 = createmesh(gamecamera)
                Else
                    local0\Field13 = createmesh(gamecamera2)
                EndIf
                local4 = createsurface(local0\Field13, $00)
                addvertex(local4, -1.0, -0.15, 0.0, 0.0, 0.0, 1.0)
                addvertex(local4, 1.0, -0.15, 0.0, 0.0, 0.0, 1.0)
                addvertex(local4, -1.0, 1.0, 0.0, 0.0, 0.0, 1.0)
                addvertex(local4, 1.0, 1.0, 0.0, 0.0, 0.0, 1.0)
                addtriangle(local4, $00, $02, $03)
                addtriangle(local4, $00, $03, $01)
                scalemesh(local0\Field13, 1.1, 1.1, 1.0)
                entitycolor(local0\Field13, 0.0, 0.0, 255.0)
                moveentity(local0\Field13, 0.0, 0.0, 1.1)
                entityalpha(local0\Field13, 0.4)
            EndIf
        Case $0E
            local0\Field11\Field39 = $01
            For local3 = Each weapon
                If (local3\Field11 = local0\Field11) Then
                    If (local3\Field0 = $0E) Then
                        If (local3 <> local0) Then
                            weapondelete(local3)
                        EndIf
                    EndIf
                EndIf
            Next
            local0\Field11\Field47 = local0
    End Select
    Return local0
    Return Null
End Function
