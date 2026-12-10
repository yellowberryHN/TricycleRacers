Function bezieraddto%(arg0.bezier)
    Local local0%
    For local0 = $00 To $03 Step $01
        arg0\Field3[local0] = createcube($00)
        scaleentity(arg0\Field3[local0], 4.0, 4.0, 4.0, $00)
        positionentity(arg0\Field3[local0], arg0\Field0[local0], (arg0\Field1[local0] + 2.0), arg0\Field2[local0], $00)
        entitypickmode(arg0\Field3[local0], $02, $01)
        entitycolor(arg0\Field3[local0], 0.0, 0.0, 255.0)
    Next
    arg0\Field6 = bezierlength(arg0)
    Return $00
End Function
