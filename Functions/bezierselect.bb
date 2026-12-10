Function bezierselect.bezier(arg0%, arg1%, arg2%)
    Local local0.bezier
    Local local1%
    Local local2%
    For local0 = Each bezier
        For local1 = $00 To $03 Step $01
            entitycolor(local0\Field3[local1], 0.0, 0.0, 255.0)
        Next
    Next
    local2 = camerapick(arg0, (Float arg1), (Float arg2))
    For local0 = Each bezier
        For local1 = $00 To $03 Step $01
            entitycolor(local0\Field3[local1], 0.0, 0.0, 255.0)
            If (local2 = local0\Field3[local1]) Then
                curbezierpoint = local1
                entitycolor(local0\Field3[local1], 255.0, 255.0, 255.0)
                Return local0
            EndIf
        Next
    Next
    Return Null
End Function
