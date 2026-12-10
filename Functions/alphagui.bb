Function alphagui%()
    Local local0%
    Local local1.alphagui
    Local local2.alphamenu
    Local local3.alphagadget
    Local local4.alphagadget
    Local local5.alphagadget
    Local local6%
    Local local9%
    Local local10#
    Local local11%
    Local local12%
    Local local13%
    Local local14%
    Local local16%
    Local local18$
    Local local19#
    Local local20%
    Local local21%
    Local local25#
    If (alphatimer = $00) Then
        alphatimer = millisecs()
    EndIf
    alphadelta = ((Float (millisecs() - alphatimer)) * 0.1)
    alphatimer = millisecs()
    alphamousex = mousex()
    alphamousey = mousey()
    If (alphamousepointer <> $00) Then
        If (alphamousepointerhide = $00) Then
            positionentity(alphamousepointer, (Float alphamousex), (Float alphamousey), 0.0, $00)
        EndIf
    EndIf
    alphamouseup = $00
    If (alphamousedown = $01) Then
        If (mousedown($01) = $00) Then
            alphamouseup = $01
        EndIf
    EndIf
    If (alphamouseclick = $00) Then
        If (mousedown($01) = $01) Then
            alphamouseclick = $01
            alphamousedeactivate = $00
        EndIf
    ElseIf (alphamouseclick = $01) Then
        alphamouseclick = $02
    ElseIf (mousedown($01) = $00) Then
        alphamouseclick = $00
    EndIf
    alphamousedown = mousedown($01)
    alphamousewheel = $00
    local0 = mousez()
    If (local0 < alphamousewheelremember) Then
        alphamousewheel = $FFFFFFFF
    ElseIf (local0 > alphamousewheelremember) Then
        alphamousewheel = $01
    EndIf
    alphamousewheelremember = local0
    For local1 = Each alphagui
        local1\Field12 = Null
        local1\Field9 = Null
        local2 = local1\Field6
        local3 = local1\Field10
        local4 = (Last alphagadget)
        While (local4 <> Null)
            local4\Field12 = $00
            If (local1\Field9 = Null) Then
                If (local4\Field1\Field3 = $00) Then
                    If (local4\Field1\Field1 = local2) Then
                        If (local4\Field28 = $00) Then
                            If (alphamousex >= local4\Field4) Then
                                If (alphamousey >= local4\Field5) Then
                                    If (alphamousex <= (local4\Field4 + local4\Field6)) Then
                                        If (alphamousey <= (local4\Field5 + local4\Field7)) Then
                                            local1\Field9 = local4
                                            If (local4\Field3 > $00) Then
                                                If (((alphamousedown = $00) Or (local1\Field10 = Null)) <> 0) Then
                                                    local4\Field12 = $01
                                                EndIf
                                                local4\Field27 = $00
                                            EndIf
                                        EndIf
                                    EndIf
                                EndIf
                            EndIf
                            If (local1\Field10 = local4) Then
                                local4\Field12 = $02
                            EndIf
                        EndIf
                    EndIf
                EndIf
            EndIf
            alphagadgetfade(local4)
            local4 = (Before local4)
        Wend
        local5 = local1\Field9
        If (alphamouseclick = $01) Then
            local1\Field11 = local1\Field9
        EndIf
        If (alphamousedeactivate = $00) Then
            If (local1\Field11 = local1\Field9) Then
                local6 = $00
                If (local1\Field9 <> Null) Then
                    Select local1\Field9\Field3
                        Case $01,$02,$03,$04,$05,$06,$07,$0B
                            If (alphamouseup = $01) Then
                                local6 = $01
                            EndIf
                        Case $08,$09,$0A,$0C
                            If (alphamouseclick = $01) Then
                                local6 = $01
                            EndIf
                            If (local1\Field10 <> Null) Then
                                If (local1\Field10\Field3 = $06) Then
                                    local6 = $00
                                EndIf
                            EndIf
                    End Select
                ElseIf (alphamouseup = $01) Then
                    local1\Field10 = Null
                EndIf
                If (local6 = $01) Then
                    local1\Field10 = local1\Field9
                    local4 = local1\Field10
                    local4\Field12 = $02
                    Select local4\Field3
                        Case $01
                            If (local4\Field34 <> Null) Then
                                local1\Field8 = local1\Field6
                                local1\Field6 = local4\Field34
                                local1\Field7 = local4\Field34
                            EndIf
                        Case $02,$03,$04
                            local4\Field31[$00] = len(local4\Field30[$00])
                            local4\Field32 = (Int (((Float ((local4\Field31[$00] + $01) * local4\Field15[$00]\Field20)) * local4\Field15[$00]\Field18) - (Float local4\Field6)))
                            If (local4\Field32 < $00) Then
                                local4\Field32 = $00
                            EndIf
                            alphagadgetupdate(local4, $00)
                            flushkeys()
                        Case $06
                            local4\Field7 = local4\Field31[$02]
                            alphagadgetupdate(local4, $00)
                        Case $07
                            local9 = (Int local4\Field30[$00])
                            local9 = (local9 + $01)
                            If (local9 > local4\Field31[$00]) Then
                                local9 = $00
                            EndIf
                            local4\Field30[$00] = (Str local9)
                            alphagadgetupdate(local4, $00)
                        Case $08
                            local10 = (Float local4\Field30[$00])
                            local11 = (Int (((Float (local4\Field6 - local4\Field31[$00])) * local10) + (Float local4\Field4)))
                            If (alphamousex >= local11) Then
                                If (alphamousex <= (local4\Field31[$00] + local11)) Then
                                    local4\Field31[$01] = $00
                                    local4\Field31[$02] = (alphamousex - local11)
                                Else
                                    local4\Field31[$01] = $01
                                EndIf
                            Else
                                local4\Field31[$01] = $02
                            EndIf
                        Case $09
                            local10 = (Float local4\Field30[$00])
                            local12 = (Int (((Float (local4\Field7 - local4\Field31[$00])) * local10) + (Float local4\Field5)))
                            If (alphamousey >= local12) Then
                                If (alphamousey <= (local4\Field31[$00] + local12)) Then
                                    local4\Field31[$01] = $00
                                    local4\Field31[$02] = (alphamousey - local12)
                                Else
                                    local4\Field31[$01] = $01
                                EndIf
                            Else
                                local4\Field31[$01] = $02
                            EndIf
                        Case $0A
                            local10 = (Float local4\Field30[$00])
                            local11 = (Int (((Float (local4\Field6 - local4\Field31[$00])) * local10) + (Float local4\Field4)))
                            If (alphamousex >= local11) Then
                                If (alphamousex <= (local4\Field31[$00] + local11)) Then
                                    local4\Field31[$01] = $00
                                    local4\Field31[$03] = (alphamousex - local11)
                                Else
                                    local4\Field31[$01] = $01
                                EndIf
                            Else
                                local4\Field31[$01] = $02
                            EndIf
                            local10 = (Float local4\Field30[$01])
                            local12 = (Int (((Float (local4\Field7 - local4\Field31[$00])) * local10) + (Float local4\Field5)))
                            If (alphamousey >= local12) Then
                                If (alphamousey <= (local4\Field31[$00] + local12)) Then
                                    local4\Field31[$02] = $00
                                    local4\Field31[$04] = (alphamousey - local12)
                                Else
                                    local4\Field31[$02] = $01
                                EndIf
                            Else
                                local4\Field31[$02] = $02
                            EndIf
                        Case $0B
                            local9 = (Int local4\Field30[$00])
                            local9 = ($01 - local9)
                            local4\Field30[$00] = (Str local9)
                        Case $0C
                            If (local1\Field9 = local4) Then
                                If (alphamousedown = $01) Then
                                    If (((local4\Field31[$03] = $00) Or (((Float local13) * 0.9) > (Float (alphamousex - local4\Field4)))) <> 0) Then
                                        local14 = (Int (local4\Field15[$00]\Field19 * (Float local4\Field15[$00]\Field21)))
                                        local9 = (((local4\Field33 + alphamousey) - local4\Field5) / local14)
                                        If (local9 > (local4\Field31[$00] - $01)) Then
                                            local9 = (local4\Field31[$00] - $01)
                                        EndIf
                                        If (local9 < $00) Then
                                            local9 = $00
                                        EndIf
                                        local4\Field30[$00] = (Str local9)
                                        positionentity(local4\Field29[$00], (Float local4\Field4), (Float (local4\Field5 + (local9 * local14))), 0.0, $00)
                                    EndIf
                                EndIf
                            EndIf
                    End Select
                    Insert local1\Field10 After (Last alphagadget)
                    alphagadgetupdateorder($FFFFFFFE)
                EndIf
            EndIf
        EndIf
        If (local1\Field10 <> Null) Then
            local4 = local1\Field10
            Select local1\Field10\Field3
                Case $01
                    If (local1\Field10\Field27 = $01) Then
                        local1\Field10 = Null
                    EndIf
                Case $02,$03,$04
                    local16 = getkey()
                    local6 = $00
                    Select local4\Field3
                        Case $02
                            local6 = ((local16 > $1F) And (local16 <= $FF))
                        Case $03
                            local18 = left(local4\Field30[$00], $01)
                            local6 = ((((local16 > $2F) And (local16 <= $39)) And ((local18 <> "-") Or (local4\Field31[$00] > $00))) Or (((local16 = $2D) And (local4\Field31[$00] = $00)) And (local18 <> "-")))
                        Case $04
                            local18 = left(local4\Field30[$00], $01)
                            local6 = (((((local16 > $2F) And (local16 <= $39)) And ((local18 <> "-") Or (local4\Field31[$00] > $00))) Or (((local16 = $2D) And (local4\Field31[$00] = $00)) And (local18 <> "-"))) Or ((local16 = $2E) And ((local18 <> "-") Or (local4\Field31[$00] > $00))))
                    End Select
                    If (local6 = $01) Then
                        If (((len(local4\Field30[$00]) < (Int local4\Field30[$01])) Or ((Int local4\Field30[$01]) = $00)) <> 0) Then
                            If (((local16 < local4\Field15[$00]\Field12\Field6) Or (local16 > local4\Field15[$00]\Field12\Field7)) <> 0) Then
                                local16 = asc(upper(chr(local16)))
                            EndIf
                            If (((local16 < local4\Field15[$00]\Field12\Field6) Or (local16 > local4\Field15[$00]\Field12\Field7)) <> 0) Then
                                local16 = asc(lower(chr(local16)))
                            EndIf
                            local4\Field30[$00] = ((left(local4\Field30[$00], local4\Field31[$00]) + chr(local16)) + right(local4\Field30[$00], (len(local4\Field30[$00]) - local4\Field31[$00])))
                            local4\Field31[$00] = (local4\Field31[$00] + $01)
                            local19 = ((Float local4\Field15[$00]\Field20) * local4\Field15[$00]\Field18)
                            local20 = (Int (((Float local4\Field31[$00]) * local19) - (Float local4\Field32)))
                            If (local19 > (Float local20)) Then
                                local4\Field32 = (Int ((Float local4\Field32) - local19))
                                If (local4\Field32 < $00) Then
                                    local4\Field32 = $00
                                EndIf
                            EndIf
                            If ((Float local20) > ((Float local4\Field6) - local19)) Then
                                local4\Field32 = (Int ((Float local4\Field32) + local19))
                            EndIf
                            alphagadgetupdate(local4, $00)
                        EndIf
                    EndIf
                    If ((keydown($0E) And (millisecs() > alphagadgettimer)) <> 0) Then
                        alphagadgettimer = (millisecs() + $64)
                        If (((len(local4\Field30[$00]) > $00) And (local4\Field31[$00] > $00)) <> 0) Then
                            local4\Field30[$00] = (left(local4\Field30[$00], (local4\Field31[$00] - $01)) + right(local4\Field30[$00], (len(local4\Field30[$00]) - local4\Field31[$00])))
                            local4\Field31[$00] = (local4\Field31[$00] - $01)
                            local19 = ((Float local4\Field15[$00]\Field20) * local4\Field15[$00]\Field18)
                            local20 = (Int (((Float local4\Field31[$00]) * local19) - (Float local4\Field32)))
                            If (local19 > (Float local20)) Then
                                local4\Field32 = (Int ((Float local4\Field32) - local19))
                                If (local4\Field32 < $00) Then
                                    local4\Field32 = $00
                                EndIf
                            EndIf
                            If ((Float local20) > ((Float local4\Field6) - local19)) Then
                                local4\Field32 = (Int ((Float local4\Field32) + local19))
                            EndIf
                            alphagadgetupdate(local4, $00)
                        EndIf
                    EndIf
                    If ((keydown($D3) And (millisecs() > alphagadgettimer)) <> 0) Then
                        alphagadgettimer = (millisecs() + $64)
                        If (((len(local4\Field30[$00]) > $00) And (local4\Field31[$00] < len(local4\Field30[$00]))) <> 0) Then
                            local4\Field30[$00] = (left(local4\Field30[$00], local4\Field31[$00]) + right(local4\Field30[$00], ((len(local4\Field30[$00]) - local4\Field31[$00]) - $01)))
                            alphagadgetupdate(local4, $00)
                        EndIf
                    EndIf
                    If (keyhit($CF) <> 0) Then
                        local4\Field31[$00] = len(local4\Field30[$00])
                        local4\Field32 = (Int (((Float ((local4\Field31[$00] + $01) * local4\Field15[$00]\Field20)) * local4\Field15[$00]\Field18) - (Float local4\Field6)))
                        If (local4\Field32 < $00) Then
                            local4\Field32 = $00
                        EndIf
                        alphagadgetupdate(local4, $00)
                    EndIf
                    If (keyhit($C7) <> 0) Then
                        local4\Field31[$00] = $00
                        local4\Field32 = $00
                        alphagadgetupdate(local4, $00)
                    EndIf
                    If (keyhit($CB) <> 0) Then
                        local4\Field31[$00] = (local4\Field31[$00] - $01)
                        If (local4\Field31[$00] < $00) Then
                            local4\Field31[$00] = $00
                        EndIf
                        local19 = ((Float local4\Field15[$00]\Field20) * local4\Field15[$00]\Field18)
                        local20 = (Int (((Float local4\Field31[$00]) * local19) - (Float local4\Field32)))
                        If (local19 > (Float local20)) Then
                            local4\Field32 = (Int ((Float local4\Field32) - local19))
                            If (local4\Field32 < $00) Then
                                local4\Field32 = $00
                            EndIf
                        EndIf
                        If ((Float local20) > ((Float local4\Field6) - local19)) Then
                            local4\Field32 = (Int ((Float local4\Field32) + local19))
                        EndIf
                        alphagadgetupdate(local4, $00)
                    EndIf
                    If (keyhit($CD) <> 0) Then
                        local4\Field31[$00] = (local4\Field31[$00] + $01)
                        If (local4\Field31[$00] > len(local4\Field30[$00])) Then
                            local4\Field31[$00] = len(local4\Field30[$00])
                        EndIf
                        local19 = ((Float local4\Field15[$00]\Field20) * local4\Field15[$00]\Field18)
                        local20 = (Int (((Float local4\Field31[$00]) * local19) - (Float local4\Field32)))
                        If (local19 > (Float local20)) Then
                            local4\Field32 = (Int ((Float local4\Field32) - local19))
                            If (local4\Field32 < $00) Then
                                local4\Field32 = $00
                            EndIf
                        EndIf
                        If ((Float local20) > ((Float local4\Field6) - local19)) Then
                            local4\Field32 = (Int ((Float local4\Field32) + local19))
                        EndIf
                        alphagadgetupdate(local4, $00)
                    EndIf
                    If (keyhit($1C) <> 0) Then
                        local4\Field32 = $00
                        alphagadgetupdate(local4, $00)
                        local1\Field10 = Null
                    EndIf
                Case $06
                    If (local4 = local1\Field9) Then
                        local14 = (Int (local4\Field15[$00]\Field19 * (Float local4\Field15[$00]\Field21)))
                        local21 = ((local4\Field5 + (local4\Field31[$03] Sar $01)) - (local14 Sar $01))
                        local9 = ((alphamousey - local21) / local14)
                        If (local9 < $00) Then
                            local9 = $00
                        EndIf
                        If (local9 > (local4\Field31[$00] - $01)) Then
                            local9 = (local4\Field31[$00] - $01)
                        EndIf
                        positionentity(local4\Field29[$01], (Float local4\Field4), (Float ((local9 * local14) + local21)), 0.0, $00)
                        local4\Field30[$00] = (Str local9)
                    EndIf
                    If (alphamouseclick = $01) Then
                        alphamousedeactivate = $01
                        local1\Field10 = Null
                        local4\Field12 = $00
                        local4\Field7 = local4\Field31[$03]
                        alphagadgetupdate(local4, $00)
                    EndIf
                Case $08
                    If (alphamouseclick = $01) Then
                        If (local1\Field9 <> local4) Then
                            local1\Field10 = Null
                        EndIf
                    EndIf
                    If (alphamousedown = $01) Then
                        local10 = (Float local4\Field30[$00])
                        Select local4\Field31[$01]
                            Case $00
                                If (local1\Field10 = local4) Then
                                    local10 = ((Float ((alphamousex - local4\Field31[$02]) - local4\Field4)) / (Float (local4\Field6 - local4\Field31[$00])))
                                    If (0.0 > local10) Then
                                        local10 = 0.0
                                    EndIf
                                    If (1.0 < local10) Then
                                        local10 = 1.0
                                    EndIf
                                EndIf
                            Case $01
                                local10 = (local10 + 0.01)
                                If (1.0 < local10) Then
                                    local10 = 1.0
                                EndIf
                                local11 = (Int (((Float (local4\Field6 - local4\Field31[$00])) * local10) + (Float local4\Field4)))
                                If (alphamousex <= ((local4\Field31[$00] Sar $01) + local11)) Then
                                    local4\Field31[$01] = $00
                                    local4\Field31[$02] = (local4\Field31[$00] Sar $01)
                                EndIf
                            Case $02
                                local10 = (local10 - 0.01)
                                If (0.0 > local10) Then
                                    local10 = 0.0
                                EndIf
                                local11 = (Int (((Float (local4\Field6 - local4\Field31[$00])) * local10) + (Float local4\Field4)))
                                If (alphamousex >= ((local4\Field31[$00] Sar $01) + local11)) Then
                                    local4\Field31[$01] = $00
                                    local4\Field31[$02] = (local4\Field31[$00] Sar $01)
                                EndIf
                        End Select
                        positionentity(local4\Field29[$00], (((Float (local4\Field6 - local4\Field31[$00])) * local10) + (Float local4\Field4)), (Float ((local4\Field5 + (local4\Field7 Sar $01)) - (local4\Field31[$00] Sar $01))), 0.0, $00)
                        local4\Field30[$00] = (Str local10)
                    ElseIf (local4 = local1\Field9) Then
                        local10 = (Float local4\Field30[$00])
                        local11 = (Int (((Float (local4\Field6 - local4\Field31[$00])) * local10) + (Float local4\Field4)))
                        If (alphamousex >= local11) Then
                            If (alphamousex <= (local4\Field31[$00] + local11)) Then
                                local4\Field31[$01] = $00
                                local4\Field31[$02] = (alphamousex - local11)
                            Else
                                local4\Field31[$01] = $01
                            EndIf
                        Else
                            local4\Field31[$01] = $02
                        EndIf
                    Else
                        local4\Field31[$01] = $00
                    EndIf
                Case $09
                    If (alphamouseclick = $01) Then
                        If (local1\Field9 <> local4) Then
                            local1\Field10 = Null
                        EndIf
                    EndIf
                    If (alphamousedown = $01) Then
                        local10 = (Float local4\Field30[$00])
                        Select local4\Field31[$01]
                            Case $00
                                If (local1\Field10 = local4) Then
                                    local10 = ((Float ((alphamousey - local4\Field31[$02]) - local4\Field5)) / (Float (local4\Field7 - local4\Field31[$00])))
                                    If (0.0 > local10) Then
                                        local10 = 0.0
                                    EndIf
                                    If (1.0 < local10) Then
                                        local10 = 1.0
                                    EndIf
                                EndIf
                            Case $01
                                local10 = (local10 + 0.01)
                                If (1.0 < local10) Then
                                    local10 = 1.0
                                EndIf
                                local12 = (Int (((Float (local4\Field7 - local4\Field31[$00])) * local10) + (Float local4\Field5)))
                                If (alphamousey <= ((local4\Field31[$00] Sar $01) + local12)) Then
                                    local4\Field31[$01] = $00
                                    local4\Field31[$02] = (local4\Field31[$00] Sar $01)
                                EndIf
                            Case $02
                                local10 = (local10 - 0.01)
                                If (0.0 > local10) Then
                                    local10 = 0.0
                                EndIf
                                local12 = (Int (((Float (local4\Field7 - local4\Field31[$00])) * local10) + (Float local4\Field5)))
                                If (alphamousey >= ((local4\Field31[$00] Sar $01) + local12)) Then
                                    local4\Field31[$01] = $00
                                    local4\Field31[$02] = (local4\Field31[$00] Sar $01)
                                EndIf
                        End Select
                        positionentity(local4\Field29[$00], (Float ((local4\Field4 + (local4\Field6 Sar $01)) - (local4\Field31[$00] Sar $01))), (((Float (local4\Field7 - local4\Field31[$00])) * local10) + (Float local4\Field5)), 0.0, $00)
                        local4\Field30[$00] = (Str local10)
                    ElseIf (local4 = local1\Field9) Then
                        local10 = (Float local4\Field30[$00])
                        local12 = (Int (((Float (local4\Field7 - local4\Field31[$00])) * local10) + (Float local4\Field5)))
                        If (alphamousey >= local12) Then
                            If (alphamousey <= (local4\Field31[$00] + local12)) Then
                                local4\Field31[$01] = $00
                                local4\Field31[$02] = (alphamousey - local12)
                            Else
                                local4\Field31[$01] = $01
                            EndIf
                        Else
                            local4\Field31[$01] = $02
                        EndIf
                    Else
                        local4\Field31[$01] = $00
                    EndIf
                Case $0A
                    If (alphamouseclick = $01) Then
                        If (local1\Field9 <> local4) Then
                            local1\Field10 = Null
                        EndIf
                    EndIf
                    If (alphamousedown = $01) Then
                        local10 = (Float local4\Field30[$00])
                        Select local4\Field31[$01]
                            Case $00
                                If (local1\Field10 = local4) Then
                                    local10 = ((Float ((alphamousex - local4\Field31[$03]) - local4\Field4)) / (Float (local4\Field6 - local4\Field31[$00])))
                                    If (0.0 > local10) Then
                                        local10 = 0.0
                                    EndIf
                                    If (1.0 < local10) Then
                                        local10 = 1.0
                                    EndIf
                                EndIf
                            Case $01
                                local10 = (local10 + 0.01)
                                If (1.0 < local10) Then
                                    local10 = 1.0
                                EndIf
                                local11 = (Int (((Float (local4\Field6 - local4\Field31[$00])) * local10) + (Float local4\Field4)))
                                If (alphamousex <= ((local4\Field31[$00] Sar $01) + local11)) Then
                                    local4\Field31[$01] = $00
                                    local4\Field31[$03] = (local4\Field31[$00] Sar $01)
                                EndIf
                            Case $02
                                local10 = (local10 - 0.01)
                                If (0.0 > local10) Then
                                    local10 = 0.0
                                EndIf
                                local11 = (Int (((Float (local4\Field6 - local4\Field31[$00])) * local10) + (Float local4\Field4)))
                                If (alphamousex >= ((local4\Field31[$00] Sar $01) + local11)) Then
                                    local4\Field31[$01] = $00
                                    local4\Field31[$03] = (local4\Field31[$00] Sar $01)
                                EndIf
                        End Select
                        local25 = (Float local4\Field30[$01])
                        Select local4\Field31[$02]
                            Case $00
                                If (local1\Field10 = local4) Then
                                    local25 = ((Float ((alphamousey - local4\Field31[$04]) - local4\Field5)) / (Float (local4\Field7 - local4\Field31[$00])))
                                    If (0.0 > local25) Then
                                        local25 = 0.0
                                    EndIf
                                    If (1.0 < local25) Then
                                        local25 = 1.0
                                    EndIf
                                EndIf
                            Case $01
                                local25 = (local25 + 0.01)
                                If (1.0 < local25) Then
                                    local25 = 1.0
                                EndIf
                                local12 = (Int (((Float (local4\Field7 - local4\Field31[$00])) * local25) + (Float local4\Field5)))
                                If (alphamousey <= ((local4\Field31[$00] Sar $01) + local12)) Then
                                    local4\Field31[$02] = $00
                                    local4\Field31[$04] = (local4\Field31[$00] Sar $01)
                                EndIf
                            Case $02
                                local25 = (local25 - 0.01)
                                If (0.0 > local25) Then
                                    local25 = 0.0
                                EndIf
                                local12 = (Int (((Float (local4\Field7 - local4\Field31[$00])) * local25) + (Float local4\Field5)))
                                If (alphamousey >= ((local4\Field31[$00] Sar $01) + local12)) Then
                                    local4\Field31[$02] = $00
                                    local4\Field31[$04] = (local4\Field31[$00] Sar $01)
                                EndIf
                        End Select
                        local4\Field30[$00] = (Str local10)
                        local4\Field30[$01] = (Str local25)
                        positionentity(local4\Field29[$00], (((Float (local4\Field6 - local4\Field31[$00])) * local10) + (Float local4\Field4)), (((Float (local4\Field7 - local4\Field31[$00])) * local25) + (Float local4\Field5)), 0.0, $00)
                    ElseIf (local4 = local1\Field9) Then
                        local10 = (Float local4\Field30[$00])
                        local11 = (Int (((Float (local4\Field6 - local4\Field31[$00])) * local10) + (Float local4\Field4)))
                        If (alphamousex >= local11) Then
                            If (alphamousex <= (local4\Field31[$00] + local11)) Then
                                local4\Field31[$01] = $00
                                local4\Field31[$02] = (alphamousex - local11)
                            Else
                                local4\Field31[$01] = $01
                            EndIf
                        Else
                            local4\Field31[$01] = $02
                        EndIf
                        local25 = (Float local4\Field30[$01])
                        local12 = (Int (((Float (local4\Field7 - local4\Field31[$00])) * local25) + (Float local4\Field5)))
                        If (alphamousey >= local12) Then
                            If (alphamousey <= (local4\Field31[$00] + local12)) Then
                                local4\Field31[$02] = $00
                                local4\Field31[$04] = (alphamousey - local12)
                            Else
                                local4\Field31[$02] = $01
                            EndIf
                        Else
                            local4\Field31[$02] = $02
                        EndIf
                    Else
                        local4\Field31[$01] = $00
                    EndIf
                Case $0C
                    If (local1\Field9 = local4) Then
                        local14 = (Int (local4\Field15[$00]\Field19 * (Float local4\Field15[$00]\Field21)))
                        If (alphamouseup = $01) Then
                            local1\Field12 = local4
                        EndIf
                        If (alphamousedown = $01) Then
                            If (((local4\Field31[$03] = $00) Or (((Float local4\Field6) * 0.9) > (Float (alphamousex - local4\Field4)))) <> 0) Then
                                If (alphamouseclick = $01) Then
                                    local4\Field19[$00] = 0.0
                                    entityalpha(local4\Field29[$00], 0.0)
                                EndIf
                                local9 = (((local4\Field33 + alphamousey) - local4\Field5) / local14)
                                If (local9 > (local4\Field31[$00] - $01)) Then
                                    local9 = (local4\Field31[$00] - $01)
                                EndIf
                                If (local9 < $00) Then
                                    local9 = $00
                                EndIf
                                local4\Field30[$00] = (Str local9)
                                local12 = ((local4\Field5 + (local9 * local14)) - local4\Field33)
                                If (((local12 < local4\Field5) Or (local12 > (((local4\Field5 + local4\Field7) - local14) + $01))) <> 0) Then
                                    local4\Field31[$02] = $01
                                Else
                                    local4\Field31[$02] = $00
                                    positionentity(local4\Field29[$00], (Float local4\Field4), (Float local12), 0.0, $00)
                                EndIf
                            Else
                                local4\Field33 = (Int (((Float ((alphamousey - (local4\Field31[$04] Sar $01)) - local4\Field5)) / (Float ((local4\Field7 - $01) - local4\Field31[$04]))) * (Float (local4\Field31[$01] - local4\Field7))))
                                If (local4\Field33 > ((local4\Field31[$01] - local4\Field7) + $01)) Then
                                    local4\Field33 = ((local4\Field31[$01] - local4\Field7) + $01)
                                EndIf
                                If (local4\Field33 < $00) Then
                                    local4\Field33 = $00
                                EndIf
                                local9 = (Int local4\Field30[$00])
                                local12 = ((local4\Field5 + (local9 * local14)) - local4\Field33)
                                If (((local12 < local4\Field5) Or (local12 > (((local4\Field5 + local4\Field7) - local14) + $01))) <> 0) Then
                                    local4\Field31[$02] = $01
                                Else
                                    local4\Field31[$02] = $00
                                    positionentity(local4\Field29[$00], (Float local4\Field4), (Float local12), 0.0, $00)
                                EndIf
                                local12 = (Int (((Float local4\Field33) / (Float (local4\Field31[$01] - local4\Field7))) * (Float ((local4\Field7 - $01) - local4\Field31[$04]))))
                                If (local4\Field29[$03] <> $00) Then
                                    positionentity(local4\Field29[$03], (((Float local4\Field6) * 0.9) + (Float local4\Field4)), (Float (local4\Field5 + local12)), 0.0, $00)
                                EndIf
                                alphagadgetupdate(local4, $00)
                            EndIf
                        EndIf
                        If (local4\Field31[$03] = $01) Then
                            If (alphamousewheel = $01) Then
                                local4\Field33 = (local4\Field33 - local14)
                                If (local4\Field33 < $00) Then
                                    local4\Field33 = $00
                                EndIf
                                alphagadgetupdate(local4, $00)
                                local9 = (Int local4\Field30[$00])
                                local12 = ((local4\Field5 + (local9 * local14)) - local4\Field33)
                                If (((local12 < local4\Field5) Or (local12 > (((local4\Field5 + local4\Field7) - local14) + $01))) <> 0) Then
                                    local4\Field31[$02] = $01
                                Else
                                    local4\Field31[$02] = $00
                                    positionentity(local4\Field29[$00], (Float local4\Field4), (Float local12), 0.0, $00)
                                EndIf
                                local12 = (Int (((Float local4\Field33) / (Float (local4\Field31[$01] - local4\Field7))) * (Float ((local4\Field7 - $01) - local4\Field31[$04]))))
                                If (local4\Field29[$03] <> $00) Then
                                    positionentity(local4\Field29[$03], (((Float local4\Field6) * 0.9) + (Float local4\Field4)), (Float (local4\Field5 + local12)), 0.0, $00)
                                EndIf
                            EndIf
                            If (alphamousewheel = $FFFFFFFF) Then
                                local4\Field33 = (local4\Field33 + local14)
                                If (local4\Field33 > ((local4\Field31[$01] - local4\Field7) + $01)) Then
                                    local4\Field33 = ((local4\Field31[$01] - local4\Field7) + $01)
                                EndIf
                                alphagadgetupdate(local4, $00)
                                local9 = (Int local4\Field30[$00])
                                local12 = ((local4\Field5 + (local9 * local14)) - local4\Field33)
                                If (((local12 < local4\Field5) Or (local12 > (((local4\Field5 + local4\Field7) - local14) + $01))) <> 0) Then
                                    local4\Field31[$02] = $01
                                Else
                                    local4\Field31[$02] = $00
                                    positionentity(local4\Field29[$00], (Float local4\Field4), (Float local12), 0.0, $00)
                                EndIf
                                local12 = (Int (((Float local4\Field33) / (Float (local4\Field31[$01] - local4\Field7))) * (Float ((local4\Field7 - $01) - local4\Field31[$04]))))
                                If (local4\Field29[$03] <> $00) Then
                                    positionentity(local4\Field29[$03], (((Float local4\Field6) * 0.9) + (Float local4\Field4)), (Float (local4\Field5 + local12)), 0.0, $00)
                                EndIf
                            EndIf
                        EndIf
                    EndIf
            End Select
        EndIf
        If (local5 <> Null) Then
            If (local5\Field3 = $01) Then
                If (local1\Field12 = Null) Then
                    If (alphamouseup = $01) Then
                        local1\Field12 = local5
                    EndIf
                EndIf
            ElseIf (local1\Field12 = Null) Then
                If ((((alphamouseup = $01) And (local1\Field10 = local3)) And (local1\Field9 = local3)) <> 0) Then
                    local1\Field12 = local3
                EndIf
            EndIf
        EndIf
    Next
    Return $00
End Function
