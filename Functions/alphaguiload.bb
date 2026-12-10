Function alphaguiload%(arg0$, arg1%, arg2%, arg3%, arg4%)
    Local local0$
    Local local1.alphagui
    Local local2%
    Local local3%
    Local local4%
    Local local5.alphamenu
    Local local6.alphalayer
    Local local7.alphagadget
    Local local8%
    Local local9.alphafont
    Local local10.alphatemplate
    Local local11.alphamenu
    Local local12.alphalayer
    Local local13.alphatemplate
    Local local14.alphafont
    Local local15%
    Local local16%
    Local local17%
    Local local18%
    Local local19.alphagfxfile
    Local local20.alphagadget
    If (filetype(arg0) <> $01) Then
        Return $00
    EndIf
    If (alphacamerapivot = $00) Then
        Return $00
    EndIf
    local0 = currentdir()
    changedir(alphaloadonlygetfile(arg0))
    If (arg3 = $00) Then
        arg3 = graphicswidth()
    EndIf
    If (arg4 = $00) Then
        arg4 = graphicsheight()
    EndIf
    local1 = (New alphagui)
    local1\Field2 = arg1
    local1\Field3 = arg2
    local1\Field4 = arg3
    local1\Field5 = arg4
    local2 = readfile(arg0)
    local3 = (Int readline(local2))
    If (local3 = $00) Then
        closefile(local2)
        Return $00
    EndIf
    For local4 = $01 To local3 Step $01
        local5 = (New alphamenu)
        local5\Field0 = local1
        local5\Field1 = readline(local2)
        local5\Field2 = (Int readline(local2))
        local5\Field3 = (Int readline(local2))
    Next
    local3 = (Int readline(local2))
    For local4 = $01 To local3 Step $01
        local6 = (New alphalayer)
        local6\Field0 = local1
        local6\Field2 = readline(local2)
        local6\Field3 = (Int readline(local2))
    Next
    local3 = (Int readline(local2))
    For local4 = $01 To local3 Step $01
        local7 = (New alphagadget)
        local7\Field0 = local1
        local7\Field2 = readline(local2)
        local7\Field3 = (Int readline(local2))
        local7\Field4 = (Int (((Float readline(local2)) * (Float local1\Field4)) + (Float local1\Field2)))
        local7\Field5 = (Int (((Float readline(local2)) * (Float local1\Field5)) + (Float local1\Field3)))
        local7\Field6 = (Int ((Float readline(local2)) * (Float local1\Field4)))
        local7\Field7 = (Int ((Float readline(local2)) * (Float local1\Field5)))
        local7\Field8 = (Int (((Float readline(local2)) * (Float local1\Field4)) + (Float local1\Field2)))
        local7\Field9 = (Int (((Float readline(local2)) * (Float local1\Field5)) + (Float local1\Field3)))
        local7\Field10 = (Int ((Float readline(local2)) * (Float local1\Field4)))
        local7\Field11 = (Int ((Float readline(local2)) * (Float local1\Field5)))
        local7\Field25 = readline(local2)
        local7\Field26 = (Int readline(local2))
        local7\Field28 = (Int readline(local2))
        For local8 = $00 To $04 Step $01
            local7\Field30[local8] = readline(local2)
            local7\Field31[local8] = (Int readline(local2))
        Next
        local7\Field32 = (Int readline(local2))
        local7\Field33 = (Int readline(local2))
    Next
    local3 = (Int readline(local2))
    For local4 = $01 To local3 Step $01
        local9 = (New alphafont)
        local9\Field0 = local1
        local9\Field1 = alphagetfilename(arg0, readline(local2))
        local9\Field2 = (Int readline(local2))
        local9\Field3 = (Int readline(local2))
        local9\Field4 = (Int readline(local2))
        local9\Field6 = (Int readline(local2))
        local9\Field7 = (Int readline(local2))
        local9\Field8 = (Int ((Float readline(local2)) * (Float local1\Field4)))
        local9\Field9 = (Int ((Float readline(local2)) * (Float local1\Field5)))
        local9\Field10 = ((Float readline(local2)) * (Float local1\Field4))
        local9\Field11 = ((Float readline(local2)) * (Float local1\Field5))
        local9\Field12 = readline(local2)
    Next
    local3 = (Int readline(local2))
    For local4 = $01 To local3 Step $01
        local10 = (New alphatemplate)
        local10\Field0 = local1
        local10\Field1 = (Int readline(local2))
        local10\Field2 = (Int readline(local2))
        local10\Field3 = (Int readline(local2))
        local10\Field4 = (Int readline(local2))
        local10\Field5 = alphagetfilename(arg0, readline(local2))
        local10\Field7 = (Int readline(local2))
        local10\Field8 = (Float readline(local2))
        local10\Field9 = (Int readline(local2))
        local10\Field10 = (Float readline(local2))
        local10\Field11 = (Float readline(local2))
        local10\Field13 = (Int readline(local2))
        local10\Field14 = (Int readline(local2))
        local10\Field15 = (Int readline(local2))
        local10\Field16 = (Float readline(local2))
        local10\Field17 = (Int readline(local2))
        local10\Field18 = (Float readline(local2))
        local10\Field19 = (Float readline(local2))
        local10\Field20 = (Int ((Float readline(local2)) * (Float local1\Field4)))
        local10\Field21 = (Int ((Float readline(local2)) * (Float local1\Field5)))
        local10\Field22 = readline(local2)
    Next
    For local6 = Each alphalayer
        If (local6\Field0 = local1) Then
            local6\Field1 = Null
            local3 = (Int readline(local2))
            local4 = $00
            For local11 = Each alphamenu
                If (local11\Field0 = local1) Then
                    local4 = (local4 + $01)
                    If (local4 = local3) Then
                        local6\Field1 = local11
                        Exit
                    EndIf
                EndIf
            Next
        EndIf
    Next
    For local7 = Each alphagadget
        If (local7\Field0 = local1) Then
            local7\Field1 = Null
            local3 = (Int readline(local2))
            local4 = $00
            For local12 = Each alphalayer
                If (local12\Field1\Field0 = local1) Then
                    local4 = (local4 + $01)
                    If (local4 = local3) Then
                        local7\Field1 = local12
                    EndIf
                EndIf
            Next
            local7\Field34 = Null
            local3 = (Int readline(local2))
            local4 = $00
            For local11 = Each alphamenu
                If (local11\Field0 = local1) Then
                    local4 = (local4 + $01)
                    If (local4 = local3) Then
                        local7\Field34 = local11
                        Exit
                    EndIf
                EndIf
            Next
            For local8 = $00 To $02 Step $01
                local7\Field15[local8] = Null
                local3 = (Int readline(local2))
                local4 = $00
                For local13 = Each alphatemplate
                    If (local13\Field0 = local1) Then
                        local4 = (local4 + $01)
                        If (local4 = local3) Then
                            local7\Field15[local8] = local13
                        EndIf
                    EndIf
                Next
            Next
            For local8 = $00 To $02 Step $01
                local7\Field18[local8] = Null
                local3 = (Int readline(local2))
                local4 = $00
                For local13 = Each alphatemplate
                    If (local13\Field0 = local1) Then
                        local4 = (local4 + $01)
                        If (local4 = local3) Then
                            local7\Field18[local8] = local13
                        EndIf
                    EndIf
                Next
            Next
        EndIf
    Next
    For local10 = Each alphatemplate
        If (local10\Field0 = local1) Then
            local10\Field12 = Null
            local3 = (Int readline(local2))
            local4 = $00
            For local14 = Each alphafont
                If (local14\Field0 = local1) Then
                    local4 = (local4 + $01)
                    If (local4 = local3) Then
                        local10\Field12 = local14
                    EndIf
                EndIf
            Next
        EndIf
    Next
    local15 = (Int readline(local2))
    local15 = $00
    If (local15 = $01) Then
        alphaloadextractfiles(arg0, ".alphaguitemp")
    EndIf
    closefile(local2)
    For local9 = Each alphafont
        If (local9\Field0 = local1) Then
            local16 = (local9\Field7 - local9\Field6)
            If (local15 = $00) Then
                local17 = loadanimtexture(local9\Field1, local9\Field2, local9\Field3, local9\Field4, $00, (local16 + $01))
            Else
                local17 = loadanimtexture((alphaloadonlygetfile(local9\Field1) + ".alphaguitemp"), local9\Field2, local9\Field3, local9\Field4, $00, (local16 + $01))
            EndIf
            For local8 = $00 To local16 Step $01
                local4 = (local9\Field6 + local8)
                local9\Field5[local4] = alphacreatesprite(alphacamerapivot, 1.0, 1.0)
                local18 = createbrush(255.0, 255.0, 255.0)
                brushfx(local18, $01)
                If (local17 <> $00) Then
                    brushtexture(local18, local17, local8, $00)
                EndIf
                paintsurface(getsurface(local9\Field5[local4], $01), local18)
                scalemesh(local9\Field5[local4], local9\Field10, local9\Field11, 1.0)
                freebrush(local18)
                hideentity(local9\Field5[local4])
            Next
            If (local17 <> $00) Then
                freetexture(local17)
            EndIf
        EndIf
    Next
    For local10 = Each alphatemplate
        If (local10\Field0 = local1) Then
            If (local10\Field5 <> "") Then
                If (local15 = $00) Then
                    local10\Field6 = loadtexture(local10\Field5, local10\Field7)
                Else
                    local10\Field6 = loadtexture((alphaloadonlygetfile(local10\Field5) + ".alphaguitemp"), local10\Field7)
                EndIf
            Else
                local10\Field6 = $00
            EndIf
            If (local10\Field6 <> $00) Then
                scaletexture(local10\Field6, local10\Field10, local10\Field11)
            EndIf
        EndIf
    Next
    If (local15 = $01) Then
        For local19 = Each alphagfxfile
            deletefile(local19\Field0)
        Next
        Delete Each alphagfxfile
    EndIf
    For local20 = Each alphagadget
        If (local20\Field0 = local1) Then
            alphagadgetaddto(local20)
        EndIf
    Next
    For local5 = Each alphamenu
        If (local5\Field0 = local1) Then
            local1\Field8 = local1\Field6
            local1\Field6 = local5
            local1\Field7 = local5
            Exit
        EndIf
    Next
    changedir(local0)
    Return (Handle local1)
    Return $00
End Function
