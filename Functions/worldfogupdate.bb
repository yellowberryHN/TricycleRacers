Function worldfogupdate%(arg0%)
    Local local0#
    Local local1#
    If (0.01 > trackfogintensity) Then
        camerafogmode(arg0, $00)
    Else
        camerafogmode(arg0, $01)
        camerafogcolor(arg0, (Float trackfogcolorr), (Float trackfogcolorg), (Float trackfogcolorb))
        local0 = ((1.0 - trackfogintensity) * 3000.0)
        local1 = ((1.0 - trackfogintensity) * 400.0)
        camerafogrange(arg0, local1, local0)
    EndIf
    Return $00
End Function
