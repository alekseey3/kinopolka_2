<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
                xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <xsl:template match="/director">
        <html>
            <head>
                <title>Профиль режиссёра</title>
                <style>
                    body{font-family:Arial;margin:24px;background:#0f1115;color:#eaeaea}
                    a{color:#f5c542;text-decoration:none}
                    a:hover{text-decoration:underline}
                    .nav{margin-bottom:14px}
                    .card{background:#151a22;border:1px solid rgba(255,255,255,.12);padding:16px;border-radius:14px;max-width:760px}
                    .muted{color:rgba(255,255,255,.65)}
                    .row{margin:8px 0}
                    .label{color:rgba(255,255,255,.75)}
                </style>
            </head>
            <body>
                <div class="nav card">
                    <a href="/api/directors?format=xml">← К списку режиссёров</a> |
                    <a href="/api/films?format=xml">Фильмы</a> |
                    <a href="/api/directors?format=json">JSON</a>
                </div>

                <div class="card">
                    <h2 style="margin-top:0"><xsl:value-of select="fullName"/></h2>

                    <div class="row">
                        <span class="label">Страна:</span>
                        <span class="muted"><xsl:value-of select="country"/></span>
                    </div>

                    <div class="row">
                        <span class="label">Год рождения:</span>
                        <span class="muted"><xsl:value-of select="birthYear"/></span>
                    </div>

                    <div class="row" style="margin-top:14px">
                        <a>
                            <xsl:attribute name="href">/api/directors/<xsl:value-of select="id"/>/films?format=xml</xsl:attribute>
                            Открыть фильмографию →
                        </a>
                    </div>
                </div>

            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>
