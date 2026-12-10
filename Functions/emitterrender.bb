Function emitterrender%(arg0%)
    Local local0#
    Local local1#
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    Local local6#
    Local local7#
    Local local8#
    Local local9.particle
    Local local10#
    Local local11#
    Local local12#
    Local local13#
    Local local14#
    Local local15#
    Local local16#
    Local local17#
    Local local18#
    Local local19#
    local0 = entityx(arg0, $01)
    local1 = entityy(arg0, $01)
    local2 = entityz(arg0, $01)
    tformvector(-1.0, 0.0, 0.0, arg0, $00)
    local3 = tformedx()
    local4 = tformedy()
    local5 = tformedz()
    tformvector(0.0, -1.0, 0.0, arg0, $00)
    local6 = tformedx()
    local7 = tformedy()
    local8 = tformedz()
    For local9 = Each particle
        local10 = (local3 * local9\Field20)
        local11 = ((local4 * local9\Field20) * 1.5)
        local12 = (local5 * local9\Field20)
        local13 = (local6 * local9\Field20)
        local14 = ((local7 * local9\Field20) * 1.5)
        local15 = (local8 * local9\Field20)
        local16 = (local9\Field20 / 2.0)
        local17 = (local9\Field3 - local13)
        local18 = (local9\Field4 - local14)
        local19 = (local9\Field5 - local15)
        vertexcoords(emittersurface, local9\Field2, local17, (local18 - local16), local19)
        local17 = ((local17 + local13) - local10)
        local18 = ((local18 + local14) - local11)
        local19 = ((local19 + local15) - local12)
        vertexcoords(emittersurface, (local9\Field2 + $01), local17, (local18 - local16), local19)
        local17 = ((local17 + local10) + local10)
        local18 = ((local18 + local11) + local11)
        local19 = ((local19 + local12) + local12)
        vertexcoords(emittersurface, (local9\Field2 + $02), local17, (local18 - local16), local19)
    Next
    Return $00
End Function
