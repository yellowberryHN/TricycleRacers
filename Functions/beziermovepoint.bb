Function beziermovepoint%(arg0.bezier, arg1%, arg2#, arg3#, arg4#)
    Local local2#
    Local local3#
    arg0\Field0[arg1] = arg2
    arg0\Field1[arg1] = arg3
    arg0\Field2[arg1] = arg4
    Select arg1
        Case $00
            If (arg0\Field4 <> Null) Then
                arg0\Field4\Field0[$01] = arg0\Field0[$00]
                arg0\Field4\Field2[$01] = arg0\Field2[$00]
            EndIf
        Case $01
            If (arg0\Field5 <> Null) Then
                arg0\Field5\Field0[$00] = arg0\Field0[$01]
                arg0\Field5\Field2[$00] = arg0\Field2[$01]
            EndIf
    End Select
    Return $00
    If (arg0\Field4 <> Null) Then
        Select arg1
            Case $00
                arg0\Field4\Field0[$01] = arg2
                arg0\Field4\Field2[$01] = arg4
            Case $02
                local2 = (arg0\Field0[$00] - arg0\Field0[$02])
                local3 = (arg0\Field2[$00] - arg0\Field2[$02])
                arg0\Field4\Field0[$03] = (arg0\Field0[$00] + local2)
                arg0\Field4\Field2[$03] = (arg0\Field2[$00] + local3)
        End Select
        bezierupdate(arg0\Field4, curbezier)
    EndIf
    If (arg0\Field5 <> Null) Then
        Select arg1
            Case $01
                arg0\Field5\Field0[$00] = arg2
                arg0\Field5\Field2[$00] = arg4
            Case $03
                local2 = (arg0\Field0[$01] - arg0\Field0[$03])
                local3 = (arg0\Field2[$01] - arg0\Field2[$03])
                arg0\Field5\Field0[$02] = (arg0\Field0[$01] + local2)
                arg0\Field5\Field2[$02] = (arg0\Field2[$01] + local3)
        End Select
        bezierupdate(arg0\Field5, curbezier)
    EndIf
    Return $00
End Function
