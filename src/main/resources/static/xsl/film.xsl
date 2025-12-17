<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
                xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <xsl:template match="/film">
        <html>
            <head>
                <title>Фильм</title>
                <style>
                    body{font-family:Arial;margin:24px;background:#0f1115;color:#eaeaea}
                    a{color:#f5c542;text-decoration:none}
                    a:hover{text-decoration:underline}
                    .nav{margin-bottom:14px}
                    .card{background:#151a22;border:1px solid rgba(255,255,255,.12);padding:16px;border-radius:14px;max-width:900px}
                    .muted{color:rgba(255,255,255,.65)}
                    .hit{background:#f5c542;color:#101218;padding:3px 8px;border-radius:10px;font-weight:bold;margin-left:8px}
                    .row{margin:8px 0}
                    .label{color:rgba(255,255,255,.75)}
                </style>
            </head>
            <body>
                <div class="nav card">
                    <a href="/api/films?format=xml">← К списку фильмов</a> |
                    <a href="/api/directors?format=xml">Режиссёры</a> |
                    <a href="/api/films?format=json">JSON</a>
                </div>

                <div class="card">
                    <h2 style="margin-top:0"><xsl:value-of select="title"/></h2>

                    <div class="row">
                        <span class="label">Год:</span>
                        <span class="muted"><xsl:value-of select="releaseYear"/></span>
                    </div>

                    <div class="row">
                        <span class="label">Длительность:</span>
                        <span class="muted"><xsl:value-of select="durationMin"/> мин</span>
                    </div>

                    <div class="row">
                        <span class="label">Рейтинг:</span>
                        <span class="muted"><xsl:value-of select="rating"/></span>
                        <xsl:if test="number(rating) &gt;= 8.0">
                            <span class="hit">Хит</span>
                        </xsl:if>
                    </div>

                    <div class="row">
                        <span class="label">Режиссёр:</span>
                        <a>
                            <xsl:attribute name="href">/api/directors/<xsl:value-of select="director/id"/>?format=xml</xsl:attribute>
                            <xsl:value-of select="director/fullName"/>
                        </a>
                    </div>

                    <div class="row">
                        <span class="label">Описание:</span>
                        <div class="muted"><xsl:value-of select="description"/></div>
                    </div>
                </div>

            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>
