Function loadingscreen%()
    Local local0%
    local0 = loadimage("Gfx\Loading.png")
    midhandle(local0)
    If (local0 <> $00) Then
        drawimage(local0, (graphicswidth() Sar $01), (graphicsheight() Sar $01), $00)
        freeimage(local0)
    EndIf
    flip($01)
    Return $00
End Function
