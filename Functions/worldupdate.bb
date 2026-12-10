Function worldupdate%()
    Local local0#
    local0 = (Float (millisecs() Sar $04))
    positionentity(worldwaterplane, 0.0, ((sin(local0) * 0.5) + -10.0), 0.0, $00)
    watertextureu = (watertextureu + 0.001)
    watertexturev = (watertexturev + 0.002)
    positiontexture(worldwaterplanetexture, watertextureu, watertexturev)
    Return $00
End Function
