Function bezierlength#(arg0.bezier)
    Local local0#
    Local local1#
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    Local local6#
    Local local7#
    Local local8#
    local0 = 0.0
    local1 = ((((((3.0 * arg0\Field0[$02]) * ((1.0 - local0) ^ 2.0)) * local0) + (((1.0 - local0) ^ 3.0) * arg0\Field0[$00])) + (((3.0 * arg0\Field0[$03]) * (1.0 - local0)) * (local0 ^ 2.0))) + ((local0 ^ 3.0) * arg0\Field0[$01]))
    local2 = ((((((3.0 * arg0\Field2[$02]) * ((1.0 - local0) ^ 2.0)) * local0) + (((1.0 - local0) ^ 3.0) * arg0\Field2[$00])) + (((3.0 * arg0\Field2[$03]) * (1.0 - local0)) * (local0 ^ 2.0))) + ((local0 ^ 3.0) * arg0\Field2[$01]))
    local3 = local1
    local4 = local2
    For local0 = 0.0 To 1.0 Step 0.001
        local1 = ((((((3.0 * arg0\Field0[$02]) * ((1.0 - local0) ^ 2.0)) * local0) + (((1.0 - local0) ^ 3.0) * arg0\Field0[$00])) + (((3.0 * arg0\Field0[$03]) * (1.0 - local0)) * (local0 ^ 2.0))) + ((local0 ^ 3.0) * arg0\Field0[$01]))
        local2 = ((((((3.0 * arg0\Field2[$02]) * ((1.0 - local0) ^ 2.0)) * local0) + (((1.0 - local0) ^ 3.0) * arg0\Field2[$00])) + (((3.0 * arg0\Field2[$03]) * (1.0 - local0)) * (local0 ^ 2.0))) + ((local0 ^ 3.0) * arg0\Field2[$01]))
        local5 = (local3 - local1)
        local6 = (local4 - local2)
        local7 = sqr(((local5 * local5) + (local6 * local6)))
        local8 = (local8 + local7)
        local3 = local1
        local4 = local2
    Next
    Return local8
    Return 0.0
End Function
