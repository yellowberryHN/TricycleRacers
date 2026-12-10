Function alphagadgetfade%(arg0.alphagadget)
    Local local0#
    Local local1%
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    Local local7%
    Local local8$
    If ((((arg0\Field1\Field3 = $00) And (arg0\Field1\Field1 = arg0\Field1\Field1\Field0\Field6)) And (arg0\Field28 = $00)) <> 0) Then
        If (arg0\Field3 = $00) Then
            local0 = (((arg0\Field15[$00]\Field8 - arg0\Field16[$00]) / 20.0) * alphadelta)
            arg0\Field16[local1] = (arg0\Field16[$00] + local0)
            entityalpha(arg0\Field17[$00], arg0\Field16[$00])
        Else
            For local1 = $00 To $02 Step $01
                If (local1 = arg0\Field12) Then
                    local0 = (((arg0\Field15[local1]\Field8 - arg0\Field16[local1]) / 20.0) * alphadelta)
                    If (arg0\Field16[$02] >= (arg0\Field15[$02]\Field8 - 0.05)) Then
                        arg0\Field27 = $01
                    Else
                        arg0\Field27 = $00
                    EndIf
                Else
                    local0 = (((- arg0\Field16[local1]) / 20.0) * alphadelta)
                    If (0.005 > arg0\Field16[local1]) Then
                        arg0\Field16[local1] = 0.0
                    EndIf
                EndIf
                arg0\Field16[local1] = (arg0\Field16[local1] + local0)
                entityalpha(arg0\Field17[local1], arg0\Field16[local1])
            Next
        EndIf
        local2 = (((arg0\Field15[arg0\Field12]\Field16 - arg0\Field20) / 20.0) * alphadelta)
        arg0\Field20 = (arg0\Field20 + local2)
        local3 = ((Float ((arg0\Field15[arg0\Field12]\Field13 - arg0\Field22) / $14)) * alphadelta)
        local4 = ((Float ((arg0\Field15[arg0\Field12]\Field14 - arg0\Field23) / $14)) * alphadelta)
        local5 = ((Float ((arg0\Field15[arg0\Field12]\Field15 - arg0\Field24) / $14)) * alphadelta)
        arg0\Field22 = (Int ((Float arg0\Field22) + local3))
        arg0\Field23 = (Int ((Float arg0\Field23) + local4))
        arg0\Field24 = (Int ((Float arg0\Field24) + local5))
        If (arg0\Field21 <> $00) Then
            entityalpha(arg0\Field21, arg0\Field20)
            entitycolor(arg0\Field21, (Float arg0\Field22), (Float arg0\Field23), (Float arg0\Field24))
        EndIf
        Select arg0\Field3
            Case $02,$03,$04
                entityalpha(arg0\Field29[$00], arg0\Field20)
                entitycolor(arg0\Field29[$00], (Float arg0\Field22), (Float arg0\Field23), (Float arg0\Field24))
                If (arg0\Field12 = $02) Then
                    local0 = (((arg0\Field18[$00]\Field8 - arg0\Field19[$00]) / 20.0) * alphadelta)
                    arg0\Field19[$00] = (arg0\Field19[$00] + local0)
                    entityalpha(arg0\Field29[$01], arg0\Field19[$00])
                Else
                    local0 = (((- arg0\Field19[$00]) / 20.0) * alphadelta)
                    arg0\Field19[$00] = (arg0\Field19[$00] + local0)
                    entityalpha(arg0\Field29[$01], arg0\Field19[$00])
                EndIf
            Case $06
                entityalpha(arg0\Field29[$02], arg0\Field20)
                entitycolor(arg0\Field29[$02], (Float arg0\Field22), (Float arg0\Field23), (Float arg0\Field24))
                If (arg0\Field12 = $02) Then
                    local0 = (((arg0\Field18[$00]\Field8 - arg0\Field19[$00]) / 20.0) * alphadelta)
                    arg0\Field19[$00] = (arg0\Field19[$00] + local0)
                    entityalpha(arg0\Field29[$00], arg0\Field19[$00])
                    local0 = (((arg0\Field18[$01]\Field8 - arg0\Field19[$01]) / 20.0) * alphadelta)
                    arg0\Field19[$01] = (arg0\Field19[$01] + local0)
                    entityalpha(arg0\Field29[$01], arg0\Field19[$01])
                Else
                    local0 = (((- arg0\Field19[$00]) / 20.0) * alphadelta)
                    arg0\Field19[$00] = (arg0\Field19[$00] + local0)
                    entityalpha(arg0\Field29[$00], arg0\Field19[$00])
                    local0 = (((- arg0\Field19[$01]) / 20.0) * alphadelta)
                    arg0\Field19[$01] = (arg0\Field19[$01] + local0)
                    entityalpha(arg0\Field29[$01], arg0\Field19[$01])
                EndIf
            Case $07
                entityalpha(arg0\Field29[$00], arg0\Field20)
                entitycolor(arg0\Field29[$00], (Float arg0\Field22), (Float arg0\Field23), (Float arg0\Field24))
            Case $08,$09,$0A
                local0 = (((arg0\Field18[$00]\Field8 - arg0\Field19[$00]) / 20.0) * alphadelta)
                arg0\Field19[$00] = (arg0\Field19[$00] + local0)
                entityalpha(arg0\Field29[$00], arg0\Field19[$00])
            Case $0B
                local7 = (Int arg0\Field30[$00])
                If (local7 = $00) Then
                    local0 = (((arg0\Field18[$00]\Field8 - arg0\Field19[$00]) / 20.0) * alphadelta)
                    arg0\Field19[$00] = (arg0\Field19[$00] + local0)
                    entityalpha(arg0\Field29[$00], arg0\Field19[$00])
                    local0 = (((- arg0\Field19[$01]) / 20.0) * alphadelta)
                    arg0\Field19[$01] = (arg0\Field19[$01] + local0)
                    entityalpha(arg0\Field29[$01], arg0\Field19[$01])
                Else
                    local0 = (((- arg0\Field19[$00]) / 20.0) * alphadelta)
                    arg0\Field19[$00] = (arg0\Field19[$00] + local0)
                    entityalpha(arg0\Field29[$00], arg0\Field19[$00])
                    local0 = (((arg0\Field18[$01]\Field8 - arg0\Field19[$01]) / 20.0) * alphadelta)
                    arg0\Field19[$01] = (arg0\Field19[$01] + local0)
                    entityalpha(arg0\Field29[$01], arg0\Field19[$01])
                EndIf
            Case $0C
                If (arg0\Field31[$02] = $00) Then
                    local0 = (((arg0\Field18[$00]\Field8 - arg0\Field19[$00]) / 20.0) * alphadelta)
                    arg0\Field19[$00] = (arg0\Field19[$00] + local0)
                    entityalpha(arg0\Field29[$00], arg0\Field19[$00])
                Else
                    local0 = (((- arg0\Field19[$00]) / 20.0) * alphadelta)
                    arg0\Field19[$00] = (arg0\Field19[$00] + local0)
                    entityalpha(arg0\Field29[$00], arg0\Field19[$00])
                EndIf
                entityalpha(arg0\Field29[$01], arg0\Field20)
                entitycolor(arg0\Field29[$01], (Float arg0\Field22), (Float arg0\Field23), (Float arg0\Field24))
                If (arg0\Field31[$03] = $01) Then
                    local0 = (((arg0\Field18[$01]\Field8 - arg0\Field19[$01]) / 20.0) * alphadelta)
                    arg0\Field19[$01] = (arg0\Field19[$01] + local0)
                    entityalpha(arg0\Field29[$02], arg0\Field19[$01])
                    local0 = (((arg0\Field18[$02]\Field8 - arg0\Field19[$02]) / 20.0) * alphadelta)
                    arg0\Field19[$02] = (arg0\Field19[$02] + local0)
                    entityalpha(arg0\Field29[$03], arg0\Field19[$02])
                EndIf
        End Select
    Else
        arg0\Field27 = $00
        If (arg0\Field1\Field1\Field0\Field10 = arg0) Then
            If (arg0\Field3 = $06) Then
                arg0\Field12 = $00
                arg0\Field7 = arg0\Field31[$03]
                local8 = alphagettext(arg0\Field30[$01], (Int arg0\Field30[$00]))
                If (arg0\Field29[$02] <> $00) Then
                    freeentity(arg0\Field29[$02])
                EndIf
                arg0\Field29[$02] = alphafonttextclip(arg0, arg0\Field4, arg0\Field5, arg0\Field6, arg0\Field7, (arg0\Field4 + (arg0\Field6 Sar $01)), (arg0\Field5 + (arg0\Field7 Sar $01)), local8, arg0\Field15[$00]\Field12, $01, $01, arg0\Field15[$00]\Field18, arg0\Field15[$00]\Field19, arg0\Field15[$00]\Field20, arg0\Field15[$00]\Field21)
                entitycolor(arg0\Field29[$02], (Float arg0\Field15[arg0\Field12]\Field13), (Float arg0\Field15[arg0\Field12]\Field14), (Float arg0\Field15[arg0\Field12]\Field15))
                entityalpha(arg0\Field29[$02], arg0\Field20)
                alphagadgetupdateorder($FFFFFFFE)
            EndIf
            arg0\Field1\Field1\Field0\Field10 = Null
        EndIf
        local0 = (((- arg0\Field16[$00]) / 20.0) * alphadelta)
        arg0\Field16[$00] = (arg0\Field16[$00] + local0)
        If (0.005 > arg0\Field16[$00]) Then
            arg0\Field16[$00] = 0.0
        EndIf
        entityalpha(arg0\Field17[$00], arg0\Field16[$00])
        If (arg0\Field3 > $00) Then
            local0 = (((- arg0\Field16[$01]) / 20.0) * alphadelta)
            arg0\Field16[$01] = (arg0\Field16[$01] + local0)
            entityalpha(arg0\Field17[$01], arg0\Field16[$01])
            local0 = (((- arg0\Field16[$02]) / 20.0) * alphadelta)
            arg0\Field16[$02] = (arg0\Field16[$02] + local0)
            entityalpha(arg0\Field17[$02], arg0\Field16[$02])
        EndIf
        If (0.005 > arg0\Field20) Then
            arg0\Field20 = 0.0
        EndIf
        local0 = (((- arg0\Field20) / 20.0) * alphadelta)
        arg0\Field20 = (arg0\Field20 + local0)
        If (arg0\Field21 <> $00) Then
            entityalpha(arg0\Field21, arg0\Field20)
        EndIf
        Select arg0\Field3
            Case $02,$03,$04
                entityalpha(arg0\Field29[$00], arg0\Field20)
                local0 = (((- arg0\Field19[$00]) / 20.0) * alphadelta)
                arg0\Field19[$00] = (arg0\Field19[$00] + local0)
                entityalpha(arg0\Field29[$01], arg0\Field19[$00])
            Case $06
                entityalpha(arg0\Field29[$02], arg0\Field20)
                local0 = (((- arg0\Field19[$00]) / 20.0) * alphadelta)
                arg0\Field19[$00] = (arg0\Field19[$00] + local0)
                entityalpha(arg0\Field29[$00], arg0\Field19[$00])
                local0 = (((- arg0\Field19[$01]) / 20.0) * alphadelta)
                arg0\Field19[$01] = (arg0\Field19[$01] + local0)
                entityalpha(arg0\Field29[$01], arg0\Field19[$01])
            Case $07
                entityalpha(arg0\Field29[$00], arg0\Field20)
            Case $08,$09,$0A
                local0 = (((- arg0\Field19[$00]) / 20.0) * alphadelta)
                arg0\Field19[$00] = (arg0\Field19[$00] + local0)
                entityalpha(arg0\Field29[$00], arg0\Field19[$00])
            Case $0B
                local0 = (((- arg0\Field19[$00]) / 20.0) * alphadelta)
                arg0\Field19[$00] = (arg0\Field19[$00] + local0)
                entityalpha(arg0\Field29[$00], arg0\Field19[$00])
                local0 = (((- arg0\Field19[$01]) / 20.0) * alphadelta)
                arg0\Field19[$01] = (arg0\Field19[$01] + local0)
                entityalpha(arg0\Field29[$01], arg0\Field19[$01])
            Case $0C
                local0 = (((- arg0\Field19[$00]) / 20.0) * alphadelta)
                arg0\Field19[$00] = (arg0\Field19[$00] + local0)
                entityalpha(arg0\Field29[$00], arg0\Field19[$00])
                entityalpha(arg0\Field29[$01], arg0\Field20)
                If (arg0\Field31[$03] = $01) Then
                    local0 = (((- arg0\Field19[$01]) / 20.0) * alphadelta)
                    arg0\Field19[$01] = (arg0\Field19[$01] + local0)
                    entityalpha(arg0\Field29[$02], arg0\Field19[$01])
                    local0 = (((- arg0\Field19[$02]) / 20.0) * alphadelta)
                    arg0\Field19[$02] = (arg0\Field19[$02] + local0)
                    entityalpha(arg0\Field29[$03], arg0\Field19[$02])
                EndIf
        End Select
    EndIf
    Return $00
End Function
