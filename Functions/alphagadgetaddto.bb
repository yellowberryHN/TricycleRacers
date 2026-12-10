Function alphagadgetaddto%(arg0.alphagadget)
    Local local0%
    Local local2%
    Local local3%
    If (arg0\Field17[$00] <> $00) Then
        freeentity(arg0\Field17[$00])
        arg0\Field17[$00] = $00
    EndIf
    If (arg0\Field17[$01] <> $00) Then
        freeentity(arg0\Field17[$01])
        arg0\Field17[$01] = $00
    EndIf
    If (arg0\Field17[$02] <> $00) Then
        freeentity(arg0\Field17[$02])
        arg0\Field17[$02] = $00
    EndIf
    If (arg0\Field3 = $00) Then
        arg0\Field17[$00] = alphacreatesprite(alphacamerapivot, (Float arg0\Field10), (Float arg0\Field11))
        If (arg0\Field15[$00]\Field6 <> $00) Then
            entitytexture(arg0\Field17[$00], arg0\Field15[$00]\Field6, $00, $00)
        EndIf
    Else
        For local0 = $00 To $02 Step $01
            arg0\Field17[local0] = alphacreatesprite(alphacamerapivot, (Float arg0\Field10), (Float arg0\Field11))
            If (arg0\Field15[local0]\Field6 <> $00) Then
                entitytexture(arg0\Field17[local0], arg0\Field15[local0]\Field6, $00, $00)
            EndIf
        Next
    EndIf
    If (arg0\Field29[$00] <> $00) Then
        freeentity(arg0\Field29[$00])
        arg0\Field29[$00] = $00
    EndIf
    If (arg0\Field29[$01] <> $00) Then
        freeentity(arg0\Field29[$01])
        arg0\Field29[$01] = $00
    EndIf
    If (arg0\Field29[$02] <> $00) Then
        freeentity(arg0\Field29[$02])
        arg0\Field29[$02] = $00
    EndIf
    If (arg0\Field29[$03] <> $00) Then
        freeentity(arg0\Field29[$03])
        arg0\Field29[$03] = $00
    EndIf
    Select arg0\Field3
        Case $02,$03,$04
            arg0\Field29[$01] = alphacreatesprite(alphacamerapivot, (arg0\Field15[$00]\Field18 * (Float arg0\Field15[$00]\Field20)), (arg0\Field15[$00]\Field19 * (Float arg0\Field15[$00]\Field21)))
            If (arg0\Field18[$00]\Field6 <> $00) Then
                entitytexture(arg0\Field29[$01], arg0\Field18[$00]\Field6, $00, $00)
            EndIf
            entityalpha(arg0\Field29[$01], arg0\Field19[$00])
            entitycolor(arg0\Field29[$01], (Float arg0\Field18[$00]\Field2), (Float arg0\Field18[$00]\Field3), (Float arg0\Field18[$00]\Field4))
            entityblend(arg0\Field29[$01], arg0\Field18[$00]\Field9)
            arg0\Field31[$00] = len(arg0\Field30[$00])
        Case $06
            arg0\Field31[$00] = alphacounttext(arg0\Field30[$01])
            arg0\Field31[$01] = (Int (((Float arg0\Field31[$00]) * arg0\Field15[$00]\Field19) * (Float arg0\Field15[$00]\Field21)))
            local2 = (Int (arg0\Field15[$00]\Field19 * (Float arg0\Field15[$00]\Field21)))
            arg0\Field31[$02] = (((arg0\Field7 Sar $01) - (local2 Sar $01)) + arg0\Field31[$01])
            arg0\Field31[$03] = arg0\Field7
            arg0\Field29[$00] = alphacreatesprite(alphacamerapivot, (Float arg0\Field6), (Float arg0\Field31[$01]))
            If (arg0\Field18[$00]\Field6 <> $00) Then
                entitytexture(arg0\Field29[$00], arg0\Field18[$00]\Field6, $00, $00)
            EndIf
            entityalpha(arg0\Field29[$00], arg0\Field19[$00])
            entitycolor(arg0\Field29[$00], (Float arg0\Field18[$00]\Field2), (Float arg0\Field18[$00]\Field3), (Float arg0\Field18[$00]\Field4))
            entityblend(arg0\Field29[$00], arg0\Field18[$00]\Field9)
            arg0\Field29[$01] = alphacreatesprite(alphacamerapivot, (Float arg0\Field6), (arg0\Field15[$00]\Field19 * (Float arg0\Field15[$00]\Field21)))
            If (arg0\Field18[$01]\Field6 <> $00) Then
                entitytexture(arg0\Field29[$01], arg0\Field18[$01]\Field6, $00, $00)
            EndIf
            entityalpha(arg0\Field29[$01], arg0\Field19[$01])
            entitycolor(arg0\Field29[$01], (Float arg0\Field18[$01]\Field2), (Float arg0\Field18[$01]\Field3), (Float arg0\Field18[$01]\Field4))
            entityblend(arg0\Field29[$01], arg0\Field18[$01]\Field9)
        Case $07
            arg0\Field31[$00] = (alphacounttext(arg0\Field30[$01]) - $01)
        Case $08
            local3 = (arg0\Field6 Sar $01)
            If (arg0\Field7 < arg0\Field6) Then
                local3 = arg0\Field7
            EndIf
            arg0\Field31[$00] = local3
            arg0\Field29[$00] = alphacreatesprite(alphacamerapivot, (Float local3), (Float local3))
            If (arg0\Field18[$00]\Field6 <> $00) Then
                entitytexture(arg0\Field29[$00], arg0\Field18[$00]\Field6, $00, $00)
            EndIf
            entityalpha(arg0\Field29[$00], arg0\Field19[$00])
            entitycolor(arg0\Field29[$00], (Float arg0\Field18[$00]\Field2), (Float arg0\Field18[$00]\Field3), (Float arg0\Field18[$00]\Field4))
            entityblend(arg0\Field29[$00], arg0\Field18[$00]\Field9)
        Case $09
            local3 = (arg0\Field7 Sar $01)
            If (arg0\Field6 < arg0\Field7) Then
                local3 = arg0\Field6
            EndIf
            arg0\Field31[$00] = local3
            arg0\Field29[$00] = alphacreatesprite(alphacamerapivot, (Float local3), (Float local3))
            If (arg0\Field18[$00]\Field6 <> $00) Then
                entitytexture(arg0\Field29[$00], arg0\Field18[$00]\Field6, $00, $00)
            EndIf
            entityalpha(arg0\Field29[$00], arg0\Field19[$00])
            entitycolor(arg0\Field29[$00], (Float arg0\Field18[$00]\Field2), (Float arg0\Field18[$00]\Field3), (Float arg0\Field18[$00]\Field4))
            entityblend(arg0\Field29[$00], arg0\Field18[$00]\Field9)
        Case $0A
            local3 = arg0\Field7
            If (arg0\Field6 < arg0\Field7) Then
                local3 = arg0\Field6
            EndIf
            arg0\Field31[$00] = (Int ((Float local3) * 0.33))
            arg0\Field29[$00] = alphacreatesprite(alphacamerapivot, (Float arg0\Field31[$00]), (Float arg0\Field31[$00]))
            If (arg0\Field18[$00]\Field6 <> $00) Then
                entitytexture(arg0\Field29[$00], arg0\Field18[$00]\Field6, $00, $00)
            EndIf
            entityalpha(arg0\Field29[$00], arg0\Field19[$00])
            entitycolor(arg0\Field29[$00], (Float arg0\Field18[$00]\Field2), (Float arg0\Field18[$00]\Field3), (Float arg0\Field18[$00]\Field4))
            entityblend(arg0\Field29[$00], arg0\Field18[$00]\Field9)
        Case $0B
            For local0 = $00 To $01 Step $01
                arg0\Field29[local0] = alphacreatesprite(alphacamerapivot, (Float arg0\Field6), (Float arg0\Field7))
                If (arg0\Field18[local0]\Field6 <> $00) Then
                    entitytexture(arg0\Field29[local0], arg0\Field18[local0]\Field6, $00, $00)
                EndIf
                entityalpha(arg0\Field29[local0], arg0\Field19[local0])
                entitycolor(arg0\Field29[local0], (Float arg0\Field18[local0]\Field2), (Float arg0\Field18[local0]\Field3), (Float arg0\Field18[local0]\Field4))
                entityblend(arg0\Field29[local0], arg0\Field18[local0]\Field9)
            Next
        Case $0C
            arg0\Field31[$00] = alphacounttext(arg0\Field30[$01])
            arg0\Field31[$01] = (Int (((Float arg0\Field31[$00]) * arg0\Field15[$00]\Field19) * (Float arg0\Field15[$00]\Field21)))
            arg0\Field31[$03] = (arg0\Field31[$01] > arg0\Field7)
            If (arg0\Field31[$03] = $00) Then
                arg0\Field33 = $00
                arg0\Field29[$00] = alphacreatesprite(alphacamerapivot, (Float arg0\Field6), (arg0\Field15[$00]\Field19 * (Float arg0\Field15[$00]\Field21)))
            Else
                arg0\Field29[$00] = alphacreatesprite(alphacamerapivot, ((Float arg0\Field6) * 0.9), (arg0\Field15[$00]\Field19 * (Float arg0\Field15[$00]\Field21)))
            EndIf
            If (arg0\Field18[$00]\Field6 <> $00) Then
                entitytexture(arg0\Field29[$00], arg0\Field18[$00]\Field6, $00, $00)
            EndIf
            entityalpha(arg0\Field29[$00], arg0\Field19[$00])
            entitycolor(arg0\Field29[$00], (Float arg0\Field18[$00]\Field2), (Float arg0\Field18[$00]\Field3), (Float arg0\Field18[$00]\Field4))
            entityblend(arg0\Field29[$00], arg0\Field18[$00]\Field9)
            If (arg0\Field31[$03] = $01) Then
                arg0\Field29[$02] = alphacreatesprite(alphacamerapivot, ((Float arg0\Field6) * 0.1), (Float arg0\Field7))
                If (arg0\Field18[$01]\Field6 <> $00) Then
                    entitytexture(arg0\Field29[$02], arg0\Field18[$01]\Field6, $00, $00)
                EndIf
                entityalpha(arg0\Field29[$02], arg0\Field19[$01])
                entitycolor(arg0\Field29[$02], (Float arg0\Field18[$01]\Field2), (Float arg0\Field18[$01]\Field3), (Float arg0\Field18[$01]\Field4))
                entityblend(arg0\Field29[$02], arg0\Field18[$01]\Field9)
                If ((Float arg0\Field7) > ((Float arg0\Field6) * 0.1)) Then
                    arg0\Field31[$04] = (Int ((Float arg0\Field6) * 0.1))
                Else
                    arg0\Field31[$04] = arg0\Field7
                EndIf
                arg0\Field29[$03] = alphacreatesprite(alphacamerapivot, (Float arg0\Field31[$04]), (Float arg0\Field31[$04]))
                If (arg0\Field18[$02]\Field6 <> $00) Then
                    entitytexture(arg0\Field29[$03], arg0\Field18[$02]\Field6, $00, $00)
                EndIf
                entityalpha(arg0\Field29[$03], arg0\Field19[$02])
                entitycolor(arg0\Field29[$03], (Float arg0\Field18[$02]\Field2), (Float arg0\Field18[$02]\Field3), (Float arg0\Field18[$02]\Field4))
                entityblend(arg0\Field29[$03], arg0\Field18[$02]\Field9)
                For local0 = $00 To $02 Step $01
                    scalemesh(arg0\Field17[local0], (1.0 / (Float arg0\Field6)), 1.0, 0.0)
                    scalemesh(arg0\Field17[local0], ((Float arg0\Field6) * 0.9), 1.0, 0.0)
                Next
            Else
                arg0\Field29[$01] = $00
                arg0\Field29[$02] = $00
            EndIf
    End Select
    alphagadgetupdate(arg0, $00)
    alphagadgetupdate(arg0, $01)
    alphagadgetmove(arg0, arg0\Field4, arg0\Field5)
    Return $00
End Function
