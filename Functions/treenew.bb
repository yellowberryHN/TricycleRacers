Function treenew.tree(arg0%, arg1#, arg2#, arg3#, arg4%)
    Local local0.tree
    local0 = (New tree)
    local0\Field0 = arg0
    local0\Field1 = arg1
    local0\Field2 = arg2
    local0\Field3 = arg3
    local0\Field4 = rand($00, $F4240)
    Select local0\Field0
        Case $00
            local0\Field5 = rnd(1.8, 4.0)
            local0\Field6 = rnd(0.5, 2.0)
            local0\Field7 = rnd(2.0, 6.0)
            local0\Field8 = rand($02, $03)
            local0\Field9 = rand($01, $03)
            local0\Field10 = 1.0
            local0\Field11 = $00
            local0\Field12 = $96
            local0\Field13 = $00
        Case $01
            local0\Field5 = rnd(4.0, 6.0)
            local0\Field6 = rnd(0.8, 1.0)
            local0\Field7 = rnd(2.5, 4.0)
            local0\Field8 = rand($02, $03)
            local0\Field9 = rand($01, $01)
            local0\Field10 = 0.65
            local0\Field11 = $00
            local0\Field12 = $BE
            local0\Field13 = $00
        Case $02
            local0\Field5 = rnd(0.65, 0.8)
            local0\Field6 = rnd(0.25, 0.6)
            local0\Field7 = rnd(1.0, 1.0)
            local0\Field8 = rand($01, $03)
            local0\Field9 = rand($01, $02)
            local0\Field10 = 0.45
            local0\Field11 = $00
            local0\Field12 = $96
            local0\Field13 = $00
        Case $03
            local0\Field5 = rnd(0.4, 0.8)
            local0\Field6 = rnd(0.25, 0.6)
            local0\Field7 = rnd(1.0, 1.0)
            local0\Field8 = rand($01, $03)
            local0\Field9 = rand($01, $02)
            local0\Field10 = 0.35
            local0\Field11 = $B4
            local0\Field12 = $00
            local0\Field13 = $00
        Case $04
            local0\Field5 = rnd(1.8, 4.0)
            local0\Field6 = rnd(0.5, 2.0)
            local0\Field7 = rnd(2.0, 6.0)
            local0\Field8 = rand($02, $03)
            local0\Field9 = rand($01, $03)
            local0\Field10 = 0.0
            local0\Field11 = $00
            local0\Field12 = $96
            local0\Field13 = $00
    End Select
    If (arg4 = $00) Then
        treeupdate()
    EndIf
    Return local0
    Return Null
End Function
