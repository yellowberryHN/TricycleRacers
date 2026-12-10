Function bezierupdate%(arg0.bezier, arg1.bezier)
    Local local0%
    For local0 = $00 To $03 Step $01
        positionentity(arg0\Field3[local0], arg0\Field0[local0], arg0\Field1[local0], arg0\Field2[local0], $00)
    Next
    Return $00
End Function
