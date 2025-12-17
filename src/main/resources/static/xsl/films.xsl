<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
                xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <xsl:template match="/films">
        <html>
            <head>
                <title>Фильмы</title>
                <style>
                    body{font-family:Arial;margin:24px;background:#0f1115;color:#eaeaea}
                    a{color:#f5c542;text-decoration:none}
                    a:hover{text-decoration:underline}
                    table{border-collapse:collapse;width:100%;margin-top:12px}
                    th,td{border:1px solid rgba(255,255,255,.12);padding:10px;vertical-align:top}
                    th{background:#151a22}
                    .nav{margin-bottom:14px}
                    .card{background:#151a22;border:1px solid rgba(255,255,255,.12);padding:14px;border-radius:14px}
                    .muted{color:rgba(255,255,255,.65)}
                    .hit{background:#f5c542;color:#101218;padding:3px 8px;border-radius:10px;font-weight:bold;margin-left:8px}
                </style>
            </head>
            <body>
                <div class="nav card">
                    <b>REST (XML + XSL):</b>
                    <a href="/api/directors?format=xml">Режиссёры</a> |
                    <a href="/api/films?format=xml">Фильмы</a> |
                    <a href="/api/films?format=json">JSON</a>
                </div>

                <h1>Фильмы</h1>
                <div class="muted">Список фильмов (есть ссылки на режиссёра и карточку фильма).</div>

                <table>
                    <tr>
                        <th>ID</th>
                        <th>Название</th>
                        <th>Год</th>
                        <th>Рейтинг</th>
                        <th>Режиссёр</th>
                        <th>Карточка</th>
                    </tr>

                    <xsl:for-each select="film">
                        <tr>
                            <td><xsl:value-of select="id"/></td>
                            <td><xsl:value-of select="title"/></td>
                            <td><xsl:value-of select="releaseYear"/></td>
                            <td>
                                <xsl:value-of select="rating"/>
                                <xsl:if test="number(rating) &gt;= 8.0">
                                    <span class="hit">Хит</span>
                                </xsl:if>
                            </td>

                            <td>
                                <a>
                                    <xsl:attribute name="href">/api/directors/<xsl:value-of select="director/id"/>?format=xml</xsl:attribute>
                                    <xsl:value-of select="director/fullName"/>
                                </a>
                            </td>

                            <td>
                                <a>
                                    <xsl:attribute name="href">/api/films/<xsl:value-of select="id"/>?format=xml</xsl:attribute>
                                    Открыть
                                </a>
                            </td>
                        </tr>
                    </xsl:for-each>
                </table>

            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>
